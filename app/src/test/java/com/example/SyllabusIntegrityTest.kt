package com.example

import com.example.data.learning.LearningContentEngine
import com.example.data.model.BhelSubjects
import com.example.data.seed.BhelSeedContent
import com.example.data.seed.OfficialSyllabusSeed
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SyllabusIntegrityTest {

    @Test
    fun `contains exact 4 main subjects`() {
        val subjects = OfficialSyllabusSeed.officialTopics.map { it.subject }.distinct()
        assertEquals(
            listOf(
                "Electrical Engineering",
                "Reasoning – 20 questions",
                "English – 20 questions",
                "General Knowledge – 10 questions"
            ),
            subjects
        )
    }

    @Test
    fun `electrical engineering contains exact 11 required topics in order`() {
        val eeTopics = OfficialSyllabusSeed.officialTopics
            .filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
            .sortedBy { it.topicNumber }
            .map { it.title }

        assertEquals(
            listOf(
                "Basic Electrical Engineering",
                "Engineering Materials",
                "Electronics",
                "Electrical Instruments and Measurements",
                "Electrical Machines",
                "Electrical Design",
                "Power Plant Engineering",
                "Transmission and Distribution",
                "Power Electronics",
                "Electric Traction",
                "Microprocessors Development System"
            ),
            eeTopics
        )
    }

    @Test
    fun `every topic has preserved subtopics with unique ids`() {
        val topicIds = OfficialSyllabusSeed.officialTopics.map { it.id }.toSet()
        val subtopics = OfficialSyllabusSeed.officialSubtopics

        assertEquals(subtopics.size, subtopics.map { it.id }.toSet().size)
        topicIds.forEach { tid ->
            assertTrue("Topic $tid must have subtopics", subtopics.any { it.topicId == tid })
        }
        val eeSubtopicsCount = subtopics.count { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
        assertEquals(122, eeSubtopicsCount)
    }

    @Test
    fun `all study blocks and questions reference valid topic ids`() {
        val validTopicIds = OfficialSyllabusSeed.officialTopics.map { it.id }.toSet()
        BhelSeedContent.defaultStudyBlocks.forEach { block ->
            assertTrue("Invalid study block topicId: ${block.topicId}", block.topicId in validTopicIds)
        }
        BhelSeedContent.questionBank.forEach { q ->
            assertTrue("Invalid question topicId: ${q.topicId}", q.topicId in validTopicIds)
        }
    }

    @Test
    fun `every syllabus subtopic has a complete 9-part beginner lesson and properly labeled practice MCQs`() {
        val topicsById = OfficialSyllabusSeed.officialTopics.associateBy { it.id }
        val subtopics = OfficialSyllabusSeed.officialSubtopics
        assertTrue(subtopics.isNotEmpty())

        subtopics.forEach { sub ->
            val topic = requireNotNull(topicsById[sub.topicId]) { "Missing topic for ${sub.id}" }
            val lesson = LearningContentEngine.getLessonForSubtopic(sub, topic)

            assertTrue("Explanation missing for ${sub.id}", lesson.beginnerExplanation.isNotEmpty())
            assertTrue("Definitions missing for ${sub.id}", lesson.definitions.isNotEmpty())
            assertTrue("Formulas missing for ${sub.id}", lesson.formulas.isNotEmpty())
            lesson.formulas.forEach { f ->
                assertTrue("Formula units missing for ${sub.id}", f.symbolsAndUnits.isNotBlank())
            }
            assertTrue("Solved numericals missing for ${sub.id}", lesson.solvedNumericals.isNotEmpty())
            assertTrue("Exam points missing for ${sub.id}", lesson.examPoints.isNotEmpty())
            assertTrue("Common mistakes missing for ${sub.id}", lesson.commonMistakes.isNotEmpty())
            assertTrue("Practice MCQs missing for ${sub.id}", lesson.practiceMcqs.isNotEmpty())
            lesson.practiceMcqs.forEach { mcq ->
                assertTrue(
                    "Practice MCQ must be explicitly labeled as Practice Question: ${mcq.label}",
                    mcq.label.contains("Practice Question", ignoreCase = true)
                )
                assertFalse(
                    "Must never label generated MCQ as official PYQ",
                    mcq.label.contains("Official PYQ", ignoreCase = true)
                )
                assertEquals(4, mcq.options.size)
                assertTrue(mcq.correctIndex in 0..3)
            }
            assertTrue("Revision notes missing for ${sub.id}", lesson.shortRevisionNotes.isNotEmpty())
        }
    }

    @Test
    fun `formula book covers all 4 main subjects`() {
        val entries = LearningContentEngine.getAllFormulaBookEntries()
        assertTrue("Formula book should have many entries", entries.size >= 40)
        val coveredSubjects = entries.map { it.subject }.toSet()
        BhelSubjects.orderedMainSubjects.forEach { subject ->
            assertTrue("Formula book missing subject: $subject", subject in coveredSubjects)
        }
    }
}
