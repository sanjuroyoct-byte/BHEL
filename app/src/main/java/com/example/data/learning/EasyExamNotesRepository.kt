package com.example.data.learning

import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity

/**
 * Central entry point for Easy Exam Notes across all 11 Electrical modules (and clean summary sheets
 * for Non-Tech subjects), plus the daily Master Formula Sheet, 30-day plan, and Exam Day Strategy.
 */
object EasyExamNotesRepository {

    val masterFormulaSheet: List<MasterFormulaRow> get() = EasyExamNotesTopic1.masterFormulaSheet
    val thirtyDayPlan: List<String> get() = EasyExamNotesTopic1.thirtyDayPlan
    val examDayStrategy: List<String> get() = EasyExamNotesTopic1.examDayStrategy
    val topicPriorityGuide: List<EasyBullet> get() = EasyExamNotesTopic1.topicPriorityGuide

    fun getEasyNoteForSubtopic(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity
    ): EasyExamNoteSheet? {
        EasyExamNotesTopic1.subtopicNotes[subtopic.id]?.let { return it }
        EasyExamNotesDcMachines.getNoteForSubtopic(subtopic.id)?.let { return it }
        EasyExamNotesTransformers.getNoteForSubtopic(subtopic.id)?.let { return it }
        EasyExamNotesTopics2to6.getNoteForSubtopic(subtopic.id, topic.id, subtopic.title)?.let { return it }
        EasyExamNotesTopics7to11.getNoteForSubtopic(subtopic.id, topic.id, subtopic.title)?.let { return it }
        return null
    }
}
