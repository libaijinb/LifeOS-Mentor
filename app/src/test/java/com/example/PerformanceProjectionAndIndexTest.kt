package com.example

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.DocumentEntity
import com.example.data.LifeOSDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class PerformanceProjectionAndIndexTest {

    private lateinit var db: LifeOSDatabase

    @Before
    fun setUp() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            LifeOSDatabase::class.java
        ).allowMainThreadQueries().build()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun documentSummaryProjectionTruncatesHeavyContentAndObserveLoadsFullDoc() = runBlocking {
        val dao = db.lifeOSDao()
        val hugeBody = "A".repeat(25_000)
        val docId = dao.insertDocument(
            DocumentEntity(
                title = "长篇知识文档",
                content = hugeBody,
                summary = "核心摘要",
                domains = "编程开发",
                cognitiveLevel = "MODEL",
                primaryDomainId = "programming"
            )
        ).toInt()

        val summaries = dao.getAllDocumentSummaries().first()
        assertEquals(1, summaries.size)
        assertEquals("长篇知识文档", summaries[0].title)
        assertEquals(120, summaries[0].contentPreview.length)

        val fullDoc = dao.observeDocumentById(docId).first()
        assertNotNull(fullDoc)
        assertEquals(25_000, fullDoc!!.content.length)
    }

    @Test
    fun databaseCreatesPerformanceIndexes() {
        val indexNames = mutableSetOf<String>()
        db.openHelper.readableDatabase.query(
            "SELECT name FROM sqlite_master WHERE type = 'index'"
        ).use { cursor ->
            while (cursor.moveToNext()) {
                indexNames.add(cursor.getString(0))
            }
        }
        val expected = listOf(
            "idx_documents_createdAt",
            "idx_documents_mdPath",
            "idx_insights_documentId",
            "idx_insights_createdAt",
            "idx_learning_tasks_completed_due",
            "idx_learning_tasks_linkedDocId",
            "idx_coaching_messages_doc_created",
            "idx_daily_check_ins_date",
            "idx_habit_check_ins_habit_date",
            "idx_habit_check_ins_date",
            "idx_knowledge_links_source",
            "idx_knowledge_links_target"
        )
        expected.forEach { name ->
            assertTrue("Missing index: $name", name in indexNames)
        }
    }
}
