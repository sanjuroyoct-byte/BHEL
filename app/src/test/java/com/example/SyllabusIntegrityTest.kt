package com.example

import com.example.data.model.BhelSubjects
import com.example.data.seed.BhelSeedContent
import com.example.data.seed.OfficialSyllabusSeed
import org.junit.Assert.assertEquals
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
}
