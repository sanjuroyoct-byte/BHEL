package com.example.data.pathway

import com.example.data.mastery.MasteryActionType
import com.example.data.mastery.MasteryState
import com.example.data.mastery.SubtopicMasterySnapshot
import com.example.data.mastery.TopicMasterySnapshot
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.BhelSubjects
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.roundToInt

enum class PathwayRecommendationReason(val badge: String) {
    RECOVER_WEAK_CONCEPT("Fix Weak Concept First"),
    FIX_PREREQUISITE("Master Prerequisite First"),
    REFRESH_RETENTION("Retention Check Due"),
    FINISH_IN_PROGRESS("Finish Active Lesson"),
    NEXT_SEQUENTIAL_LESSON("Next Prerequisite Lesson"),
    PATHWAY_COMPLETE("All 11 Topics Mastered")
}

data class PathwayLessonNode(
    val spec: PathwayLessonSpec,
    val subtopic: SyllabusSubtopicEntity,
    val topicTitle: String,
    val topicPathwayOrder: Int,
    val isCompleted: Boolean,
    val masteryState: MasteryState,
    val retentionPercent: Int,
    val conceptTestPassed: Boolean,
    val masteryTestPassed: Boolean,
    val unresolvedWeakConcepts: List<String>,
    val prerequisitesSatisfied: Boolean,
    val unmetPrerequisiteTitles: List<String>,
    val recommendedAiStep: Int,
    val recommendedActionLabel: String
)

data class PathwayTopicNode(
    val spec: PathwayTopicSpec,
    val topic: SyllabusTopicEntity,
    val masteryState: MasteryState,
    val completedLessons: Int,
    val masteredLessons: Int,
    val totalLessons: Int,
    val completionPercent: Int,
    val masteryPercent: Int,
    val averageRetentionPercent: Int,
    val prerequisitesSatisfied: Boolean,
    val prerequisiteTopicTitles: List<String>,
    val unmetPrerequisiteTopicTitles: List<String>,
    val lessons: List<PathwayLessonNode>,
    val beginnerLessons: List<PathwayLessonNode>,
    val intermediateLessons: List<PathwayLessonNode>,
    val examLevelLessons: List<PathwayLessonNode>,
    val topicNextLesson: PathwayLessonNode?
)

data class StageProgressSummary(
    val stage: PathwayStage,
    val completedLessons: Int,
    val masteredLessons: Int,
    val totalLessons: Int
) {
    val masteryPercent: Int
        get() = if (totalLessons > 0) ((masteredLessons.toFloat() / totalLessons) * 100f).roundToInt() else 0

    val completionPercent: Int
        get() = if (totalLessons > 0) ((completedLessons.toFloat() / totalLessons) * 100f).roundToInt() else 0
}

enum class DailyWorkloadKind(val label: String) {
    NEW_LESSON("Prerequisite Lesson"),
    WEAK_RECOVERY("Weak Concept Repair"),
    FORMULA_REVISION("Formula Revision"),
    NUMERICAL_PRACTICE("Numerical Practice")
}

data class DailyWorkloadItem(
    val id: String,
    val kind: DailyWorkloadKind,
    val title: String,
    val subtitle: String,
    val durationMinutes: Int,
    val topicId: String,
    val subtopicId: String?,
    val targetAiStep: Int
)

data class DailyPathwayWorkloadPlan(
    val studentDailyMinutes: Int,
    val electricalBudgetMinutes: Int,
    val totalPlannedMinutes: Int,
    val newLessonsCount: Int,
    val formulaRevisionMinutes: Int,
    val numericalPracticeMinutes: Int,
    val remainingLessonsCount: Int,
    val estimatedDaysToFinishElectrical: Int,
    val items: List<DailyWorkloadItem>
)

data class PathwayRecommendation(
    val reason: PathwayRecommendationReason,
    val lesson: PathwayLessonNode?,
    val headline: String,
    val rationale: String,
    val targetAiStep: Int,
    val ctaLabel: String
)

data class ElectricalPathwaySnapshot(
    val topics: List<PathwayTopicNode> = emptyList(),
    val stageSummaries: List<StageProgressSummary> = emptyList(),
    val totalLessons: Int = 0,
    val completedLessons: Int = 0,
    val masteredLessons: Int = 0,
    val revisionDueLessons: Int = 0,
    val overallMasteryPercent: Int = 0,
    val overallCompletionPercent: Int = 0,
    val recommendation: PathwayRecommendation? = null,
    val dailyWorkload: DailyPathwayWorkloadPlan? = null
)

/**
 * Pure Kotlin domain engine computing the live Beginner-to-BHEL Learning Pathway across all 11
 * Electrical topics and all 122 official subtopics, driven strictly by real student mastery,
 * prerequisite readiness, weak concepts, and daily study time availability.
 */
object BeginnerToBhelPathwayEngine {

    fun compute(
        topics: List<SyllabusTopicEntity>,
        subtopics: List<SyllabusSubtopicEntity>,
        subtopicMasteryById: Map<String, SubtopicMasterySnapshot>,
        topicMasteryById: Map<String, TopicMasterySnapshot>,
        unresolvedWeakConcepts: List<AiWeakConceptEntity>,
        practiceAttempts: List<PracticeAttemptEntity>,
        dailyTargetMinutes: Int
    ): ElectricalPathwaySnapshot {
        val topicsById = topics.associateBy { it.id }
        val subtopicsById = subtopics.associateBy { it.id }
        val weakBySubId = unresolvedWeakConcepts
            .filter { !it.isResolved }
            .groupBy { it.subtopicId }

        // First pass: evaluate whether each subtopic counts as "understood enough" to unlock dependents
        // A prerequisite is satisfied once its lesson is completed OR it is Mastered (and has no unresolved weak concepts)
        fun isSubtopicPrereqSatisfied(subId: String): Boolean {
            val sub = subtopicsById[subId] ?: return true
            val snap = subtopicMasteryById[subId]
            val hasWeak = weakBySubId[subId].orEmpty().isNotEmpty() || sub.isWeak
            if (hasWeak) return false
            if (snap != null) {
                return snap.state == MasteryState.MASTERED ||
                    (snap.lessonCompleted && snap.state != MasteryState.REVISION_DUE)
            }
            return sub.isCompleted && !sub.needsRevision
        }

        val allLessonNodes = mutableListOf<PathwayLessonNode>()
        val topicNodes = mutableListOf<PathwayTopicNode>()

        for (topicSpec in BeginnerToBhelPathwayCatalog.orderedElectricalTopics) {
            val topicEntity = topicsById[topicSpec.topicId] ?: continue

            val lessonNodes = topicSpec.lessons
                .sortedBy { it.lessonOrderInTopic }
                .mapNotNull { spec ->
                    val sub = subtopicsById[spec.subtopicId] ?: return@mapNotNull null
                    val snap = subtopicMasteryById[sub.id]
                    val unmetPrereqs = spec.prerequisiteSubtopicIds
                        .filter { !isSubtopicPrereqSatisfied(it) }
                        .mapNotNull { pid -> subtopicsById[pid]?.title }

                    val masteryState = snap?.state ?: when {
                        sub.needsRevision || sub.isWeak -> MasteryState.REVISION_DUE
                        sub.isCompleted -> MasteryState.PRACTISING
                        else -> MasteryState.NOT_STARTED
                    }

                    PathwayLessonNode(
                        spec = spec,
                        subtopic = sub,
                        topicTitle = topicEntity.title,
                        topicPathwayOrder = topicSpec.pathwayOrder,
                        isCompleted = sub.isCompleted || (snap?.lessonCompleted == true),
                        masteryState = masteryState,
                        retentionPercent = snap?.retentionPercent ?: 0,
                        conceptTestPassed = snap?.conceptTestPassed ?: false,
                        masteryTestPassed = snap?.masteryTestPassed ?: false,
                        unresolvedWeakConcepts = snap?.unresolvedWeakConcepts
                            ?: weakBySubId[sub.id].orEmpty().map { it.conceptTitle },
                        prerequisitesSatisfied = unmetPrereqs.isEmpty(),
                        unmetPrerequisiteTitles = unmetPrereqs,
                        recommendedAiStep = snap?.nextAction?.targetStepNumber ?: 1,
                        recommendedActionLabel = snap?.nextAction?.buttonLabel ?: "Start Lesson"
                    )
                }

            allLessonNodes.addAll(lessonNodes)

            val total = lessonNodes.size
            val completed = lessonNodes.count { it.isCompleted }
            val mastered = lessonNodes.count { it.masteryState == MasteryState.MASTERED }
            val compPct = if (total > 0) ((completed.toFloat() / total) * 100f).roundToInt() else 0
            val mastPct = if (total > 0) ((mastered.toFloat() / total) * 100f).roundToInt() else 0

            val prereqTitles = topicSpec.prerequisiteTopicIds.mapNotNull { topicsById[it]?.title }
            val unmetTopicPrereqs = topicSpec.prerequisiteTopicIds.filter { prereqTopicId ->
                val prereqSubs = subtopics.filter { it.topicId == prereqTopicId }
                val doneCount = prereqSubs.count { isSubtopicPrereqSatisfied(it.id) }
                prereqSubs.isNotEmpty() && doneCount < ceil(prereqSubs.size * 0.5).toInt()
            }.mapNotNull { topicsById[it]?.title }

            val topicMastery = topicMasteryById[topicEntity.id]
            val topicState = topicMastery?.state ?: when {
                total == 0 -> MasteryState.NOT_STARTED
                mastered == total -> MasteryState.MASTERED
                lessonNodes.any { it.masteryState == MasteryState.REVISION_DUE } -> MasteryState.REVISION_DUE
                lessonNodes.any { it.masteryState == MasteryState.PRACTISING } || mastered > 0 -> MasteryState.PRACTISING
                lessonNodes.any { it.masteryState == MasteryState.LEARNING } -> MasteryState.LEARNING
                else -> MasteryState.NOT_STARTED
            }

            val topicNext = selectNextLessonForList(lessonNodes, subtopicMasteryById)

            topicNodes.add(
                PathwayTopicNode(
                    spec = topicSpec,
                    topic = topicEntity,
                    masteryState = topicState,
                    completedLessons = completed,
                    masteredLessons = mastered,
                    totalLessons = total,
                    completionPercent = compPct,
                    masteryPercent = mastPct,
                    averageRetentionPercent = topicMastery?.averageRetentionPercent ?: 0,
                    prerequisitesSatisfied = unmetTopicPrereqs.isEmpty(),
                    prerequisiteTopicTitles = prereqTitles,
                    unmetPrerequisiteTopicTitles = unmetTopicPrereqs,
                    lessons = lessonNodes,
                    beginnerLessons = lessonNodes.filter { it.spec.stage == PathwayStage.BEGINNER },
                    intermediateLessons = lessonNodes.filter { it.spec.stage == PathwayStage.INTERMEDIATE },
                    examLevelLessons = lessonNodes.filter { it.spec.stage == PathwayStage.EXAM_LEVEL },
                    topicNextLesson = topicNext
                )
            )
        }

        val stageSummaries = PathwayStage.entries.map { stage ->
            val inStage = allLessonNodes.filter { it.spec.stage == stage }
            StageProgressSummary(
                stage = stage,
                completedLessons = inStage.count { it.isCompleted },
                masteredLessons = inStage.count { it.masteryState == MasteryState.MASTERED },
                totalLessons = inStage.size
            )
        }

        val totalLessons = allLessonNodes.size
        val completedLessons = allLessonNodes.count { it.isCompleted }
        val masteredLessons = allLessonNodes.count { it.masteryState == MasteryState.MASTERED }
        val revisionDueLessons = allLessonNodes.count { it.masteryState == MasteryState.REVISION_DUE }
        val overallMasteryPct = if (totalLessons > 0) ((masteredLessons.toFloat() / totalLessons) * 100f).roundToInt() else 0
        val overallCompletionPct = if (totalLessons > 0) ((completedLessons.toFloat() / totalLessons) * 100f).roundToInt() else 0

        val recommendation = computeAdaptiveRecommendation(
            allLessons = allLessonNodes,
            subtopicMasteryById = subtopicMasteryById,
            practiceAttempts = practiceAttempts
        )

        val workload = buildManageableDailyWorkload(
            allLessons = allLessonNodes,
            topicNodes = topicNodes,
            recommendation = recommendation,
            dailyTargetMinutes = dailyTargetMinutes
        )

        return ElectricalPathwaySnapshot(
            topics = topicNodes,
            stageSummaries = stageSummaries,
            totalLessons = totalLessons,
            completedLessons = completedLessons,
            masteredLessons = masteredLessons,
            revisionDueLessons = revisionDueLessons,
            overallMasteryPercent = overallMasteryPct,
            overallCompletionPercent = overallCompletionPct,
            recommendation = recommendation,
            dailyWorkload = workload
        )
    }

    private fun selectNextLessonForList(
        lessons: List<PathwayLessonNode>,
        subtopicMasteryById: Map<String, SubtopicMasterySnapshot>
    ): PathwayLessonNode? {
        return lessons.firstOrNull {
            it.masteryState == MasteryState.REVISION_DUE &&
                (it.unresolvedWeakConcepts.isNotEmpty() || subtopicMasteryById[it.subtopic.id]?.needsReteachBeforeRetest == true)
        }
            ?: lessons.firstOrNull { it.masteryState == MasteryState.REVISION_DUE }
            ?: lessons.firstOrNull { it.masteryState == MasteryState.PRACTISING }
            ?: lessons.firstOrNull { it.masteryState == MasteryState.LEARNING }
            ?: lessons.firstOrNull { it.masteryState == MasteryState.NOT_STARTED }
            ?: lessons.firstOrNull()
    }

    /**
     * Recommends the next lesson strictly based on the student's actual understanding:
     * 1. Recover any weak / failed-test concept first.
     * 2. If the student skipped ahead to an advanced lesson with unmet prerequisites, steer back to the prerequisite.
     * 3. Refresh any mastered lesson whose retention decayed into Revision Due.
     * 4. Finish any in-progress lesson (Learning / Practising) to complete its Concept & Mastery Tests.
     * 5. Advance to the next prerequisite-ready lesson in order (Beginner -> Intermediate -> Exam-Level).
     */
    private fun computeAdaptiveRecommendation(
        allLessons: List<PathwayLessonNode>,
        subtopicMasteryById: Map<String, SubtopicMasterySnapshot>,
        practiceAttempts: List<PracticeAttemptEntity>
    ): PathwayRecommendation {
        if (allLessons.isEmpty()) {
            return PathwayRecommendation(
                reason = PathwayRecommendationReason.PATHWAY_COMPLETE,
                lesson = null,
                headline = "No syllabus lessons loaded",
                rationale = "Sync or open the Learn workspace to load the 11 Electrical topics.",
                targetAiStep = 1,
                ctaLabel = "Open Learn"
            )
        }

        val lessonsById = allLessons.associateBy { it.subtopic.id }

        // 1. Weak concept / failed test recovery
        val weakLesson = allLessons.firstOrNull { lesson ->
            val snap = subtopicMasteryById[lesson.subtopic.id]
            lesson.unresolvedWeakConcepts.isNotEmpty() ||
                snap?.needsReteachBeforeRetest == true ||
                lesson.subtopic.isWeak
        }
        if (weakLesson != null) {
            val weakConcept = weakLesson.unresolvedWeakConcepts.firstOrNull() ?: weakLesson.subtopic.title
            val step = subtopicMasteryById[weakLesson.subtopic.id]?.nextAction?.targetStepNumber ?: 9
            return PathwayRecommendation(
                reason = PathwayRecommendationReason.RECOVER_WEAK_CONCEPT,
                lesson = weakLesson,
                headline = "Strengthen ${weakLesson.subtopic.title}",
                rationale = "Weak concept detected ($weakConcept). Re-learn it simply and pass a fresh ≥80% test before moving on.",
                targetAiStep = step,
                ctaLabel = "Re-Teach & Retest"
            )
        }

        // 2. Unmet prerequisite check: if student actively started/practised a lesson whose prerequisite isn't understood yet
        val skippedAhead = allLessons.firstOrNull { lesson ->
            (lesson.masteryState == MasteryState.LEARNING || lesson.masteryState == MasteryState.PRACTISING) &&
                !lesson.prerequisitesSatisfied
        }
        if (skippedAhead != null) {
            val missingPrereq = skippedAhead.spec.prerequisiteSubtopicIds
                .mapNotNull { lessonsById[it] }
                .firstOrNull { it.masteryState != MasteryState.MASTERED && !it.isCompleted }
            if (missingPrereq != null) {
                val step = subtopicMasteryById[missingPrereq.subtopic.id]?.nextAction?.targetStepNumber ?: 1
                return PathwayRecommendation(
                    reason = PathwayRecommendationReason.FIX_PREREQUISITE,
                    lesson = missingPrereq,
                    headline = "Learn Prerequisite: ${missingPrereq.subtopic.title}",
                    rationale = "Needed before ${skippedAhead.subtopic.title} (${skippedAhead.topicTitle}) so formulas and concepts click easily.",
                    targetAiStep = step,
                    ctaLabel = "Start Prerequisite"
                )
            }
        }

        // 3. Retention decay check
        val retentionDue = allLessons.firstOrNull { lesson ->
            lesson.masteryState == MasteryState.REVISION_DUE ||
                subtopicMasteryById[lesson.subtopic.id]?.isRetentionDue == true
        }
        if (retentionDue != null) {
            return PathwayRecommendation(
                reason = PathwayRecommendationReason.REFRESH_RETENTION,
                lesson = retentionDue,
                headline = "Revise ${retentionDue.subtopic.title}",
                rationale = "Retention is due (${retentionDue.retentionPercent}%). Complete a quick formula refresh & fresh Mastery Test.",
                targetAiStep = 10,
                ctaLabel = "Retention Check"
            )
        }

        // 4. Low topic practice accuracy check (<60% on >=3 Electrical practice questions -> reinforce that topic's next lesson)
        val weakPracticedTopicId = practiceAttempts
            .filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
            .groupBy { it.topicId }
            .entries
            .firstOrNull { (_, attempts) ->
                attempts.size >= 3 && (attempts.count { it.isCorrect }.toFloat() / attempts.size) < 0.60f
            }?.key
        if (weakPracticedTopicId != null) {
            val targetLesson = allLessons.firstOrNull {
                it.spec.topicId == weakPracticedTopicId && it.masteryState != MasteryState.MASTERED
            }
            if (targetLesson != null) {
                val step = if (!targetLesson.isCompleted) 1 else 6
                return PathwayRecommendation(
                    reason = PathwayRecommendationReason.RECOVER_WEAK_CONCEPT,
                    lesson = targetLesson,
                    headline = "Reinforce ${targetLesson.subtopic.title}",
                    rationale = "Recent MCQ practice accuracy in ${targetLesson.topicTitle} is below 60%. Review concepts & numericals now.",
                    targetAiStep = step,
                    ctaLabel = if (step == 6) "Practice Numericals" else "Learn Basics"
                )
            }
        }

        // 5. Finish active in-progress lesson (Practising or Learning)
        val inProgress = allLessons.firstOrNull { it.masteryState == MasteryState.PRACTISING }
            ?: allLessons.firstOrNull { it.masteryState == MasteryState.LEARNING }
        if (inProgress != null) {
            val snap = subtopicMasteryById[inProgress.subtopic.id]
            val step = snap?.nextAction?.targetStepNumber ?: if (inProgress.isCompleted) 9 else 1
            val actionLabel = snap?.nextAction?.buttonLabel ?: "Continue Lesson"
            return PathwayRecommendation(
                reason = PathwayRecommendationReason.FINISH_IN_PROGRESS,
                lesson = inProgress,
                headline = "Finish ${inProgress.subtopic.title}",
                rationale = when {
                    !inProgress.isCompleted -> "Complete the small lesson steps first, then unlock the Concept Test."
                    !inProgress.conceptTestPassed -> "Lesson complete! Pass the Concept Test (≥80%) on fresh questions."
                    else -> "Concept Test passed! Score ≥80% in the Mastery Test to earn Mastered status."
                },
                targetAiStep = step,
                ctaLabel = actionLabel
            )
        }

        // 6. Next prerequisite-ready Not Started lesson in pathway order
        val nextReady = allLessons.firstOrNull {
            it.masteryState == MasteryState.NOT_STARTED && it.prerequisitesSatisfied
        } ?: allLessons.firstOrNull { it.masteryState != MasteryState.MASTERED }

        if (nextReady != null) {
            val firstConcept = nextReady.spec.mustUnderstandFirst.firstOrNull().orEmpty()
            return PathwayRecommendation(
                reason = PathwayRecommendationReason.NEXT_SEQUENTIAL_LESSON,
                lesson = nextReady,
                headline = "Topic ${nextReady.topicPathwayOrder} · ${nextReady.subtopic.title}",
                rationale = "${nextReady.spec.stage.shortLabel} (${nextReady.spec.estimatedMinutes} min) · Start with: $firstConcept",
                targetAiStep = 1,
                ctaLabel = "Start Lesson"
            )
        }

        // 7. All 122 Electrical lessons mastered!
        return PathwayRecommendation(
            reason = PathwayRecommendationReason.PATHWAY_COMPLETE,
            lesson = allLessons.firstOrNull(),
            headline = "All 11 Electrical Topics Mastered!",
            rationale = "Every official Electrical subtopic is mastered. Maintain speed with full 150-question BHEL mock tests.",
            targetAiStep = 8,
            ctaLabel = "Quick Formula Revise"
        )
    }

    /**
     * Builds a realistic, non-overwhelming daily Electrical pathway workload scaled to the
     * student's configured daily study hours (default 8h -> ~5.5h Electrical + room for Reasoning/English/GK).
     */
    private fun buildManageableDailyWorkload(
        allLessons: List<PathwayLessonNode>,
        topicNodes: List<PathwayTopicNode>,
        recommendation: PathwayRecommendation,
        dailyTargetMinutes: Int
    ): DailyPathwayWorkloadPlan {
        val safeDaily = dailyTargetMinutes.coerceIn(120, 720)
        // Allocate ~65% of daily time to Electrical Engineering (matches 100/150 = 66.7% BHEL exam weight!)
        val electricalBudget = ((safeDaily * 0.65f) / 15f).roundToInt().coerceAtLeast(6) * 15

        // Reserve dedicated slots for Formula Revision + Numerical Practice every day
        val formulaMins = when {
            electricalBudget >= 270 -> 35
            electricalBudget >= 180 -> 25
            else -> 20
        }
        val numericalMins = when {
            electricalBudget >= 270 -> 60
            electricalBudget >= 180 -> 45
            else -> 30
        }

        val items = mutableListOf<DailyWorkloadItem>()
        var usedMinutes = 0

        // 1. Weak / revision recovery item first (max 1 per day so student isn't overwhelmed)
        val urgentWeak = allLessons.firstOrNull {
            it.masteryState == MasteryState.REVISION_DUE || it.unresolvedWeakConcepts.isNotEmpty()
        }
        if (urgentWeak != null) {
            val dur = 35
            items.add(
                DailyWorkloadItem(
                    id = "wl_weak_${urgentWeak.subtopic.id}",
                    kind = DailyWorkloadKind.WEAK_RECOVERY,
                    title = "Repair: ${urgentWeak.subtopic.title}",
                    subtitle = "${urgentWeak.topicTitle} · Re-teach weak concept & fresh test",
                    durationMinutes = dur,
                    topicId = urgentWeak.spec.topicId,
                    subtopicId = urgentWeak.subtopic.id,
                    targetAiStep = urgentWeak.recommendedAiStep
                )
            )
            usedMinutes += dur
        }

        // 2. Cap new/active lessons to 2–4 small lessons/day within remaining budget (never dump a whole chapter!)
        val maxNewLessons = when {
            electricalBudget >= 300 -> 4
            electricalBudget >= 210 -> 3
            else -> 2
        }
        val lessonBudget = (electricalBudget - usedMinutes - formulaMins - numericalMins).coerceAtLeast(35)

        val candidateLessons = buildList {
            recommendation.lesson?.let { rec ->
                if (rec.subtopic.id != urgentWeak?.subtopic?.id && rec.masteryState != MasteryState.MASTERED) {
                    add(rec)
                }
            }
            allLessons.forEach { node ->
                if (node.masteryState != MasteryState.MASTERED &&
                    node.subtopic.id != urgentWeak?.subtopic?.id &&
                    none { it.subtopic.id == node.subtopic.id }
                ) {
                    add(node)
                }
            }
        }

        var addedLessons = 0
        var lessonMinutesUsed = 0
        for (node in candidateLessons) {
            if (addedLessons >= maxNewLessons) break
            if (addedLessons > 0 && lessonMinutesUsed + node.spec.estimatedMinutes > lessonBudget) break
            items.add(
                DailyWorkloadItem(
                    id = "wl_lesson_${node.subtopic.id}",
                    kind = DailyWorkloadKind.NEW_LESSON,
                    title = node.subtopic.title,
                    subtitle = "Topic ${node.topicPathwayOrder} · ${node.spec.stage.shortLabel} · ${node.topicTitle}",
                    durationMinutes = node.spec.estimatedMinutes,
                    topicId = node.spec.topicId,
                    subtopicId = node.subtopic.id,
                    targetAiStep = node.recommendedAiStep
                )
            )
            lessonMinutesUsed += node.spec.estimatedMinutes
            usedMinutes += node.spec.estimatedMinutes
            addedLessons++
        }

        val anchorLesson = recommendation.lesson
            ?: allLessons.firstOrNull { it.masteryState != MasteryState.MASTERED }
            ?: allLessons.firstOrNull()
        val anchorTopic = topicNodes.firstOrNull { it.topic.id == anchorLesson?.spec?.topicId }
            ?: topicNodes.firstOrNull()

        // 3. Dedicated Formula Revision block
        if (anchorTopic != null) {
            items.add(
                DailyWorkloadItem(
                    id = "wl_formula_${anchorTopic.topic.id}",
                    kind = DailyWorkloadKind.FORMULA_REVISION,
                    title = "Formula Revision · ${anchorTopic.topic.title}",
                    subtitle = anchorLesson?.spec?.formulaRevisionFocus ?: anchorTopic.spec.formulaRevisionHighlight,
                    durationMinutes = formulaMins,
                    topicId = anchorTopic.topic.id,
                    subtopicId = anchorLesson?.subtopic?.id,
                    targetAiStep = 5 // Step 5: Important formulas
                )
            )
            usedMinutes += formulaMins
        }

        // 4. Dedicated Numerical Practice block
        if (anchorTopic != null) {
            items.add(
                DailyWorkloadItem(
                    id = "wl_numerical_${anchorTopic.topic.id}",
                    kind = DailyWorkloadKind.NUMERICAL_PRACTICE,
                    title = "Numerical Drill · ${anchorTopic.topic.title}",
                    subtitle = anchorLesson?.spec?.numericalPracticeFocus ?: anchorTopic.spec.numericalPracticeHighlight,
                    durationMinutes = numericalMins,
                    topicId = anchorTopic.topic.id,
                    subtopicId = anchorLesson?.subtopic?.id,
                    targetAiStep = 6 // Step 6: Solved examples / numerical practice
                )
            )
            usedMinutes += numericalMins
        }

        val remainingLessons = allLessons.count { it.masteryState != MasteryState.MASTERED }
        val pacePerDay = max(1, addedLessons)
        val estimatedDays = if (remainingLessons == 0) 0 else ceil(remainingLessons.toDouble() / pacePerDay.toDouble()).toInt()

        return DailyPathwayWorkloadPlan(
            studentDailyMinutes = safeDaily,
            electricalBudgetMinutes = electricalBudget,
            totalPlannedMinutes = usedMinutes,
            newLessonsCount = addedLessons,
            formulaRevisionMinutes = formulaMins,
            numericalPracticeMinutes = numericalMins,
            remainingLessonsCount = remainingLessons,
            estimatedDaysToFinishElectrical = estimatedDays,
            items = items
        )
    }
}
