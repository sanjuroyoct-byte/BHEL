package com.example.data.planner

import com.example.data.model.BhelSubjects
import com.example.data.model.PlannerRevisionStatus
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PlannerTaskType
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import kotlin.math.max
import kotlin.math.roundToInt

data class DailyAllocationBreakdown(
    val totalStudyMinutes: Int,
    val techConceptMinutes: Int,
    val techPracticeMinutes: Int,
    val nonTechMinutes: Int,
    val revisionAndMistakeMinutes: Int,
    val recommendedBreaksNote: String
)

object StudyPlannerEngine {

    /**
     * Exact BHEL ST Daily Time-Split (default 8h = 480m):
     * - 50% (4h / 240m): Technical Concept Learning
     * - 25% (2h / 120m): Technical Problem-Solving & MCQs
     * - 12.5% (1h / 60m): Reasoning, English & General Knowledge
     * - 12.5% (1h / 60m): Revision & Mistake Correction
     * Proportionally scaled when the student edits daily hours.
     */
    fun computeDailyAllocation(dailyMinutes: Int = 480): DailyAllocationBreakdown {
        val total = dailyMinutes.coerceIn(120, 720)
        val techConcept = roundTo5((total * 0.50f).roundToInt())
        val techPractice = roundTo5((total * 0.25f).roundToInt())
        val nonTech = roundTo5((total * 0.125f).roundToInt())
        val revision = (total - techConcept - techPractice - nonTech).coerceAtLeast(15)
        val breaks = when {
            total >= 450 -> "Take 10-min breaks every 90 mins + one 45-min midday break between Tech Concepts & Practice"
            total >= 300 -> "Take 10-min breaks every 75 mins to preserve numerical accuracy"
            else -> "Split into two focused blocks with a 10-min eye/formula recall break"
        }
        return DailyAllocationBreakdown(
            totalStudyMinutes = total,
            techConceptMinutes = techConcept,
            techPracticeMinutes = techPractice,
            nonTechMinutes = nonTech,
            revisionAndMistakeMinutes = revision,
            recommendedBreaksNote = breaks
        )
    }

    /**
     * Generates a complete beginner-friendly day-wise study timetable covering
     * 100% of the uploaded BHEL ST 2027 syllabus (all 4 subjects, 11 EE topics,
     * and every preserved subtopic). Never marks any task complete automatically.
     */
    fun generateFullTimetable(
        topics: List<SyllabusTopicEntity>,
        subtopics: List<SyllabusSubtopicEntity>,
        dailyMinutes: Int = 480,
        startDayNumber: Int = 1
    ): List<PlannerTaskEntity> {
        val clampedDaily = dailyMinutes.coerceIn(120, 720)
        val topicsById = topics.associateBy { it.id }

        // Beginner order: Electrical Engineering Topics 1 -> 11 sequentially
        val eeSubtopics = subtopics
            .filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
            .sortedWith(
                compareBy<SyllabusSubtopicEntity> { topicsById[it.topicId]?.topicNumber ?: 99 }
                    .thenBy { it.sortOrder }
            )

        // Interleave Reasoning, English, and GK smoothly for daily non-technical balance
        val reasoningQueue = subtopics
            .filter { it.subject == BhelSubjects.REASONING }
            .sortedWith(compareBy<SyllabusSubtopicEntity> { topicsById[it.topicId]?.topicNumber ?: 99 }.thenBy { it.sortOrder })
        val englishQueue = subtopics
            .filter { it.subject == BhelSubjects.ENGLISH }
            .sortedWith(compareBy<SyllabusSubtopicEntity> { topicsById[it.topicId]?.topicNumber ?: 99 }.thenBy { it.sortOrder })
        val gkQueue = subtopics
            .filter { it.subject == BhelSubjects.GENERAL_KNOWLEDGE }
            .sortedWith(compareBy<SyllabusSubtopicEntity> { topicsById[it.topicId]?.topicNumber ?: 99 }.thenBy { it.sortOrder })

        val nonTechInterleaved = interleaveLists(listOf(reasoningQueue, englishQueue, gkQueue))

        return buildScheduleFromQueues(
            eeQueue = ArrayDeque(eeSubtopics),
            nonTechQueue = ArrayDeque(nonTechInterleaved),
            topicsById = topicsById,
            dailyMinutes = clampedDaily,
            startDayNumber = startDayNumber
        )
    }

    /**
     * Rebalances remaining uncompleted days when the student edits their daily study time,
     * keeping all completed tasks untouched and never marking any task complete automatically.
     */
    fun rebalanceForDailyMinutes(
        existingTasks: List<PlannerTaskEntity>,
        topics: List<SyllabusTopicEntity>,
        subtopics: List<SyllabusSubtopicEntity>,
        newDailyMinutes: Int,
        currentStudyDay: Int
    ): List<PlannerTaskEntity> {
        val clampedDaily = newDailyMinutes.coerceIn(120, 720)
        val topicsById = topics.associateBy { it.id }

        val completedTasks = existingTasks.filter { it.isCompleted }
        val completedCoreSubtopicIds = completedTasks
            .filter { it.typeEnum == PlannerTaskType.CORE_STUDY }
            .map { it.subtopicId }
            .toSet()

        // Preserve metadata (logged scores / revision status) on uncompleted core tasks
        val existingMetaBySubtopicId = existingTasks
            .filter { !it.isCompleted && it.typeEnum == PlannerTaskType.CORE_STUDY }
            .associateBy { it.subtopicId }

        val activeWeakTasks = existingTasks
            .filter { !it.isCompleted && it.typeEnum == PlannerTaskType.WEAK_REVISION }

        val remainingSubtopics = subtopics.filter { it.id !in completedCoreSubtopicIds }
        val eeRemaining = remainingSubtopics
            .filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
            .sortedWith(compareBy<SyllabusSubtopicEntity> { topicsById[it.topicId]?.topicNumber ?: 99 }.thenBy { it.sortOrder })

        val reasoningRem = remainingSubtopics
            .filter { it.subject == BhelSubjects.REASONING }
            .sortedWith(compareBy<SyllabusSubtopicEntity> { topicsById[it.topicId]?.topicNumber ?: 99 }.thenBy { it.sortOrder })
        val englishRem = remainingSubtopics
            .filter { it.subject == BhelSubjects.ENGLISH }
            .sortedWith(compareBy<SyllabusSubtopicEntity> { topicsById[it.topicId]?.topicNumber ?: 99 }.thenBy { it.sortOrder })
        val gkRem = remainingSubtopics
            .filter { it.subject == BhelSubjects.GENERAL_KNOWLEDGE }
            .sortedWith(compareBy<SyllabusSubtopicEntity> { topicsById[it.topicId]?.topicNumber ?: 99 }.thenBy { it.sortOrder })

        val startDay = max(1, currentStudyDay)
        val regenerated = buildScheduleFromQueues(
            eeQueue = ArrayDeque(eeRemaining),
            nonTechQueue = ArrayDeque(interleaveLists(listOf(reasoningRem, englishRem, gkRem))),
            topicsById = topicsById,
            dailyMinutes = clampedDaily,
            startDayNumber = startDay
        ).map { task ->
            val old = existingMetaBySubtopicId[task.subtopicId]
            if (old != null && task.typeEnum == PlannerTaskType.CORE_STUDY) {
                task.copy(
                    testScoreCorrect = old.testScoreCorrect,
                    testScoreTotal = old.testScoreTotal,
                    revisionStatus = old.revisionStatus,
                    isCompleted = false // never auto-complete
                )
            } else {
                task
            }
        }.toMutableList()

        // Re-attach pending auto weak-topic revisions onto the active study day
        activeWeakTasks.forEachIndexed { idx, weak ->
            regenerated.add(
                weak.copy(
                    dayNumber = startDay,
                    sortOrder = 90 + idx,
                    isCompleted = false
                )
            )
        }

        return (completedTasks + regenerated)
            .sortedWith(compareBy<PlannerTaskEntity> { it.dayNumber }.thenBy { it.sortOrder })
    }

    /**
     * Reschedules any incomplete tasks from earlier missed days (< currentStudyDay)
     * cleanly forward starting from currentStudyDay, cascading subsequent days so
     * daily workloads remain balanced and completed history is preserved.
     */
    fun rescheduleMissedTasks(
        existingTasks: List<PlannerTaskEntity>,
        currentStudyDay: Int
    ): List<PlannerTaskEntity> {
        val safeDay = max(1, currentStudyDay)
        val completed = existingTasks.filter { it.isCompleted }
        val missedIncomplete = existingTasks
            .filter { !it.isCompleted && it.dayNumber < safeDay }
            .sortedWith(compareBy<PlannerTaskEntity> { it.dayNumber }.thenBy { it.sortOrder })

        if (missedIncomplete.isEmpty()) return existingTasks

        val missedDistinctDays = missedIncomplete.map { it.dayNumber }.distinct().sorted()
        val shiftAmount = missedDistinctDays.size
        val dayIndexMap = missedDistinctDays.withIndex().associate { (idx, oldDay) ->
            oldDay to (safeDay + idx)
        }

        val shiftedMissed = missedIncomplete.map { task ->
            val newDay = dayIndexMap[task.dayNumber] ?: safeDay
            task.copy(
                dayNumber = newDay,
                isRescheduled = true,
                lastUpdatedMillis = System.currentTimeMillis()
            )
        }

        val futureIncomplete = existingTasks
            .filter { !it.isCompleted && it.dayNumber >= safeDay }
            .map { task ->
                task.copy(
                    dayNumber = task.dayNumber + shiftAmount,
                    lastUpdatedMillis = System.currentTimeMillis()
                )
            }

        return (completed + shiftedMissed + futureIncomplete)
            .sortedWith(compareBy<PlannerTaskEntity> { it.dayNumber }.thenBy { it.sortOrder })
    }

    /**
     * Explicit "Missed Selected Day" shift: pushes uncompleted tasks on fromDayNumber
     * and all following uncompleted days forward by +1 day without affecting completed tasks.
     */
    fun shiftUncompletedFromDayForward(
        existingTasks: List<PlannerTaskEntity>,
        fromDayNumber: Int
    ): List<PlannerTaskEntity> {
        val now = System.currentTimeMillis()
        return existingTasks.map { task ->
            if (!task.isCompleted && task.dayNumber >= fromDayNumber) {
                task.copy(
                    dayNumber = task.dayNumber + 1,
                    isRescheduled = task.isRescheduled || task.dayNumber == fromDayNumber,
                    lastUpdatedMillis = now
                )
            } else {
                task
            }
        }.sortedWith(compareBy<PlannerTaskEntity> { it.dayNumber }.thenBy { it.sortOrder })
    }

    /**
     * Creates an Automatic Weak-Topic Revision task if an open one doesn't already exist
     * for the given topic/subtopic. Never marks the task complete automatically.
     */
    fun createAutoWeakRevisionTask(
        topic: SyllabusTopicEntity,
        subtopic: SyllabusSubtopicEntity,
        targetDay: Int,
        existingTasks: List<PlannerTaskEntity>
    ): PlannerTaskEntity? {
        val alreadyOpen = existingTasks.any {
            !it.isCompleted &&
                it.typeEnum == PlannerTaskType.WEAK_REVISION &&
                it.topicId == topic.id &&
                it.dayNumber >= targetDay
        }
        if (alreadyOpen) return null

        val safeDay = max(1, targetDay)
        val daySortOrder = (existingTasks.filter { it.dayNumber == safeDay }.maxOfOrNull { it.sortOrder } ?: 0) + 1
        return PlannerTaskEntity(
            id = "weak_${topic.id}_${subtopic.id}_d$safeDay",
            dayNumber = safeDay,
            sortOrder = daySortOrder,
            subject = topic.subject,
            topicId = topic.id,
            topicTitle = topic.title,
            subtopicId = subtopic.id,
            subtopicTitle = "Weak-Area Revision: ${subtopic.title}",
            durationMinutes = 45,
            taskType = PlannerTaskType.WEAK_REVISION.name,
            spacedLabel = "Auto Weak-Topic Rev.",
            isCompleted = false,
            revisionStatus = PlannerRevisionStatus.WEAK_REVISION.name,
            isRescheduled = false,
            lastUpdatedMillis = System.currentTimeMillis()
        )
    }

    private fun buildScheduleFromQueues(
        eeQueue: ArrayDeque<SyllabusSubtopicEntity>,
        nonTechQueue: ArrayDeque<SyllabusSubtopicEntity>,
        topicsById: Map<String, SyllabusTopicEntity>,
        dailyMinutes: Int,
        startDayNumber: Int
    ): List<PlannerTaskEntity> {
        val tasks = mutableListOf<PlannerTaskEntity>()
        val studiedHistory = mutableListOf<Pair<Int, SyllabusSubtopicEntity>>() // (dayScheduled, subtopic)

        val eeSlotsPerDay = when {
            dailyMinutes <= 180 -> 1
            dailyMinutes <= 360 -> 2
            dailyMinutes <= 540 -> 3
            else -> 4
        }
        val nonTechSlotsPerDay = when {
            dailyMinutes <= 540 -> 1
            else -> 2
        }

        var day = startDayNumber
        var weekCounter = 1

        while (eeQueue.isNotEmpty() || nonTechQueue.isNotEmpty()) {
            val isWeeklyTestDay = ((day - startDayNumber + 1) % 7 == 0)

            if (isWeeklyTestDay) {
                tasks.addAll(
                    buildWeeklyTestDay(
                        day = day,
                        weekNum = weekCounter,
                        studiedHistory = studiedHistory,
                        topicsById = topicsById,
                        dailyMinutes = dailyMinutes
                    )
                )
                weekCounter++
                day++
                continue
            }

            val dayCoreItems = mutableListOf<SyllabusSubtopicEntity>()
            repeat(eeSlotsPerDay) {
                if (eeQueue.isNotEmpty()) dayCoreItems.add(eeQueue.removeFirst())
            }
            repeat(nonTechSlotsPerDay) {
                if (nonTechQueue.isNotEmpty()) dayCoreItems.add(nonTechQueue.removeFirst())
            }
            // If EE finished early, fill remaining slots with Non-Tech (or vice versa)
            while (dayCoreItems.size < (eeSlotsPerDay + nonTechSlotsPerDay) && (eeQueue.isNotEmpty() || nonTechQueue.isNotEmpty())) {
                if (eeQueue.isNotEmpty()) dayCoreItems.add(eeQueue.removeFirst())
                else if (nonTechQueue.isNotEmpty()) dayCoreItems.add(nonTechQueue.removeFirst())
            }

            val spacedRevMinutes = roundTo5((dailyMinutes * 0.16f).roundToInt()).coerceIn(20, 90)
            val coreBudget = max(60, dailyMinutes - spacedRevMinutes)
            val coreDurations = distributeMinutes(dayCoreItems, coreBudget)

            dayCoreItems.forEachIndexed { idx, sub ->
                val topic = topicsById[sub.topicId]
                tasks.add(
                    PlannerTaskEntity(
                        id = "plan_d${day}_c${idx + 1}_${sub.id}",
                        dayNumber = day,
                        sortOrder = idx + 1,
                        subject = sub.subject,
                        topicId = sub.topicId,
                        topicTitle = topic?.title ?: sub.subject,
                        subtopicId = sub.id,
                        subtopicTitle = sub.title,
                        durationMinutes = coreDurations[idx],
                        taskType = PlannerTaskType.CORE_STUDY.name,
                        spacedLabel = if (idx == 0) "Beginner Core" else "Daily Target",
                        isCompleted = false,
                        revisionStatus = PlannerRevisionStatus.NOT_STARTED.name
                    )
                )
                studiedHistory.add(day to sub)
            }

            // Pick a spaced revision candidate (prefer D+21, then D+7, then D+3, then D+1, else today's first item)
            val spacedCandidate = pickSpacedCandidate(day, studiedHistory)
            if (spacedCandidate != null) {
                val (intervalLabel, revSub) = spacedCandidate
                val topic = topicsById[revSub.topicId]
                tasks.add(
                    PlannerTaskEntity(
                        id = "plan_d${day}_rev_${revSub.id}",
                        dayNumber = day,
                        sortOrder = dayCoreItems.size + 1,
                        subject = revSub.subject,
                        topicId = revSub.topicId,
                        topicTitle = topic?.title ?: revSub.subject,
                        subtopicId = revSub.id,
                        subtopicTitle = "Spaced Recall: ${revSub.title}",
                        durationMinutes = spacedRevMinutes,
                        taskType = PlannerTaskType.SPACED_REVISION.name,
                        spacedLabel = intervalLabel,
                        isCompleted = false,
                        revisionStatus = PlannerRevisionStatus.SPACED_DUE.name
                    )
                )
            }

            day++
        }

        // Append final cumulative full-syllabus test & revision day if the last day wasn't already a test day
        val lastDayWasTest = tasks.lastOrNull()?.dayNumber?.let { lastD ->
            tasks.any { it.dayNumber == lastD && it.typeEnum == PlannerTaskType.WEEKLY_TEST }
        } ?: false
        if (!lastDayWasTest && studiedHistory.isNotEmpty()) {
            tasks.addAll(
                buildWeeklyTestDay(
                    day = day,
                    weekNum = weekCounter,
                    studiedHistory = studiedHistory,
                    topicsById = topicsById,
                    dailyMinutes = dailyMinutes,
                    isFinalFullMock = true
                )
            )
        }

        return tasks
    }

    private fun buildWeeklyTestDay(
        day: Int,
        weekNum: Int,
        studiedHistory: List<Pair<Int, SyllabusSubtopicEntity>>,
        topicsById: Map<String, SyllabusTopicEntity>,
        dailyMinutes: Int,
        isFinalFullMock: Boolean = false
    ): List<PlannerTaskEntity> {
        val recentWeekItems = studiedHistory.filter { it.first >= day - 6 }.map { it.second }
        val fallbackItem = studiedHistory.lastOrNull()?.second ?: return emptyList()

        val primaryEe = recentWeekItems.lastOrNull { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
            ?: studiedHistory.lastOrNull { it.second.subject == BhelSubjects.ELECTRICAL_ENGINEERING }?.second
            ?: fallbackItem
        val primaryNonTech = recentWeekItems.lastOrNull { it.subject != BhelSubjects.ELECTRICAL_ENGINEERING }
            ?: studiedHistory.lastOrNull { it.second.subject != BhelSubjects.ELECTRICAL_ENGINEERING }?.second
            ?: fallbackItem
        val d21Item = studiedHistory.firstOrNull { (day - it.first) in 18..24 }?.second
            ?: recentWeekItems.firstOrNull()
            ?: primaryEe

        val testMins = roundTo5((dailyMinutes * 0.40f).roundToInt()).coerceAtLeast(45)
        val eeRevMins = roundTo5((dailyMinutes * 0.32f).roundToInt()).coerceAtLeast(30)
        val nonTechRevMins = max(25, dailyMinutes - testMins - eeRevMins)

        val eeTopicTitle = topicsById[primaryEe.topicId]?.title ?: primaryEe.subject
        val d21TopicTitle = topicsById[d21Item.topicId]?.title ?: d21Item.subject
        val nonTechTopicTitle = topicsById[primaryNonTech.topicId]?.title ?: primaryNonTech.subject

        return listOf(
            PlannerTaskEntity(
                id = "plan_d${day}_wtest_$weekNum",
                dayNumber = day,
                sortOrder = 1,
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                topicId = primaryEe.topicId,
                topicTitle = if (isFinalFullMock) "Full-Syllabus BHEL ST Mock Test" else "Week $weekNum Cumulative Test ($eeTopicTitle)",
                subtopicId = primaryEe.id,
                subtopicTitle = if (isFinalFullMock) {
                    "Complete 4-Subject Timed CBT Simulation & Error Log"
                } else {
                    "Timed MCQ Test covering Week $weekNum Technical & General Topics"
                },
                durationMinutes = testMins,
                taskType = PlannerTaskType.WEEKLY_TEST.name,
                spacedLabel = if (isFinalFullMock) "Final CBT Mock" else "Week $weekNum Test",
                isCompleted = false,
                revisionStatus = PlannerRevisionStatus.NOT_STARTED.name
            ),
            PlannerTaskEntity(
                id = "plan_d${day}_wrev_ee_$weekNum",
                dayNumber = day,
                sortOrder = 2,
                subject = d21Item.subject,
                topicId = d21Item.topicId,
                topicTitle = d21TopicTitle,
                subtopicId = d21Item.id,
                subtopicTitle = "Spaced Formula & Diagram Recall: ${d21Item.title}",
                durationMinutes = eeRevMins,
                taskType = PlannerTaskType.SPACED_REVISION.name,
                spacedLabel = if ((day - (studiedHistory.firstOrNull { it.second.id == d21Item.id }?.first ?: day)) >= 18) {
                    "Spaced Rev · D+21"
                } else {
                    "Spaced Rev · D+7"
                },
                isCompleted = false,
                revisionStatus = PlannerRevisionStatus.SPACED_DUE.name
            ),
            PlannerTaskEntity(
                id = "plan_d${day}_wrev_gen_$weekNum",
                dayNumber = day,
                sortOrder = 3,
                subject = primaryNonTech.subject,
                topicId = primaryNonTech.topicId,
                topicTitle = nonTechTopicTitle,
                subtopicId = primaryNonTech.id,
                subtopicTitle = "Weekly Common Section Revision: ${primaryNonTech.title}",
                durationMinutes = nonTechRevMins,
                taskType = PlannerTaskType.SPACED_REVISION.name,
                spacedLabel = "Spaced Rev · D+7",
                isCompleted = false,
                revisionStatus = PlannerRevisionStatus.SPACED_DUE.name
            )
        )
    }

    private fun pickSpacedCandidate(
        currentDay: Int,
        history: List<Pair<Int, SyllabusSubtopicEntity>>
    ): Pair<String, SyllabusSubtopicEntity>? {
        if (history.isEmpty()) return null
        val d21 = history.lastOrNull { currentDay - it.first == 21 }
        if (d21 != null) return "Spaced Rev · D+21" to d21.second
        val d7 = history.lastOrNull { currentDay - it.first == 7 }
        if (d7 != null) return "Spaced Rev · D+7" to d7.second
        val d3 = history.lastOrNull { currentDay - it.first == 3 }
        if (d3 != null) return "Spaced Rev · D+3" to d3.second
        val d1 = history.lastOrNull { currentDay - it.first == 1 }
        if (d1 != null) return "Spaced Rev · D+1" to d1.second
        return "Same-Day Recall" to history.first { it.first == currentDay }.second
    }

    private fun distributeMinutes(
        items: List<SyllabusSubtopicEntity>,
        totalBudget: Int
    ): List<Int> {
        if (items.isEmpty()) return emptyList()
        val weights = items.map { if (it.subject == BhelSubjects.ELECTRICAL_ENGINEERING) 1.25f else 1.0f }
        val totalWeight = weights.sum()
        val raw = weights.map { w ->
            roundTo5(((w / totalWeight) * totalBudget).roundToInt()).coerceAtLeast(25)
        }.toMutableList()
        val diff = totalBudget - raw.sum()
        raw[0] = (raw[0] + diff).coerceAtLeast(20)
        return raw
    }

    private fun roundTo5(value: Int): Int = ((value + 2) / 5) * 5

    private fun <T> interleaveLists(lists: List<List<T>>): List<T> {
        val result = mutableListOf<T>()
        val maxLen = lists.maxOfOrNull { it.size } ?: 0
        for (i in 0 until maxLen) {
            for (list in lists) {
                if (i < list.size) result.add(list[i])
            }
        }
        return result
    }
}
