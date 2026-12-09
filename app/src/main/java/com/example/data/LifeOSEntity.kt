package com.example.data

import androidx.compose.runtime.Immutable
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Immutable
@Entity(
    tableName = "documents",
    indices = [
        Index(value = ["createdAt"], name = "idx_documents_createdAt"),
        Index(value = ["mdPath"], name = "idx_documents_mdPath")
    ]
)
data class DocumentEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val summary: String,
    val domains: String, // Comma separated, e.g. "Programming, Career"
    val cognitiveLevel: String, // FACT, INSIGHT, PRINCIPLE, MODEL
    val terminologyJson: String? = null,
    val language: String = "中文",
    val coreDebates: String? = null,
    val actionableSteps: String? = null,
    val isFlashNote: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val mdPath: String? = null,
    val sourceLabel: String? = null,
    val status: String = "active",
    val primaryDomainId: String = "",
    val secondaryDomainIds: String = "",
    val sourceAttachmentPath: String? = null,
    val sourceMimeType: String? = null,
    val sourceSha256: String? = null,
    val sourceParseVersion: Int = 1
)

/**
 * 列表/导图/工作台专用的轻量文档投影（不含几万字正文 content 与大 JSON 字段），
 * 将列表页内存占用与 Room 通知序列化开销降低 95%+，点进阅读器再按 id 懒加载完整 DocumentEntity。
 */
@Immutable
data class DocumentSummary(
    val id: Int,
    val title: String,
    val contentPreview: String = "",
    val summary: String = "",
    val domains: String = "",
    val cognitiveLevel: String = "FACT",
    val isFlashNote: Boolean = false,
    val createdAt: Long = 0L,
    val mdPath: String? = null,
    val sourceLabel: String? = null,
    val status: String = "active",
    val primaryDomainId: String = "",
    val secondaryDomainIds: String = "",
    val sourceAttachmentPath: String? = null
)

fun DocumentEntity.toSummary(): DocumentSummary = DocumentSummary(
    id = id,
    title = title,
    contentPreview = content.take(120),
    summary = summary,
    domains = domains,
    cognitiveLevel = cognitiveLevel,
    isFlashNote = isFlashNote,
    createdAt = createdAt,
    mdPath = mdPath,
    sourceLabel = sourceLabel,
    status = status,
    primaryDomainId = primaryDomainId,
    secondaryDomainIds = secondaryDomainIds,
    sourceAttachmentPath = sourceAttachmentPath
)

@Immutable
@Entity(tableName = "study_artifacts")
data class StudyArtifactEntity(
    @PrimaryKey val sourceDocumentId: Int,
    val sourceAttachmentPath: String,
    val sourceDigest: String,
    val mindmapMarkdownPath: String? = null,
    val reviewHtmlPath: String? = null,
    val status: String = "idle",
    val coveragePercent: Int = 0,
    val missingSourceAnchors: String = "",
    val sourceIndex: String = "",
    val errorMessage: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Immutable
@Entity(
    tableName = "insights",
    indices = [
        Index(value = ["documentId"], name = "idx_insights_documentId"),
        Index(value = ["createdAt"], name = "idx_insights_createdAt")
    ]
)
data class InsightEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val documentId: Int, // Refers to DocumentEntity
    val content: String,
    val domains: String,
    val cognitiveLevel: String, // FACT, INSIGHT, PRINCIPLE, MODEL
    val isConfirmed: Boolean = false, // True if user confirmed Principle Candidate -> Confirmed Principle
    val confidence: Float = 1.0f,
    val createdAt: Long = System.currentTimeMillis(),
    val aiActionGuide: String? = null,
    val mdPath: String? = null,
    val sourceLabel: String? = null,
    val primaryDomainId: String = "",
    val secondaryDomainIds: String = ""
)

@Immutable
@Entity(
    tableName = "learning_tasks",
    indices = [
        Index(value = ["isCompleted", "dueDate"], name = "idx_learning_tasks_completed_due"),
        Index(value = ["linkedDocId"], name = "idx_learning_tasks_linkedDocId")
    ]
)
data class LearningTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val linkedDocId: Int,
    val isCompleted: Boolean = false,
    val dueDate: String, // YYYY-MM-DD
    val createdAt: Long = System.currentTimeMillis(),
    val domains: String = "",
    val priority: Int = 2,
    val estimatedMinutes: Int = 10,
    val mdPath: String? = null,
    val primaryDomainId: String = "",
    val secondaryDomainIds: String = ""
)

@Immutable
@Entity(
    tableName = "coaching_messages",
    indices = [
        Index(value = ["documentId", "createdAt"], name = "idx_coaching_messages_doc_created")
    ]
)
data class CoachingMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val documentId: Int, // The document the coaching session is about
    val role: String, // "user" or "model"
    val content: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Immutable
@Entity(
    tableName = "daily_check_ins",
    indices = [
        Index(value = ["date"], name = "idx_daily_check_ins_date")
    ]
)
data class DailyCheckInEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String, // YYYY-MM-DD
    val reflectionText: String,
    val coachFeedback: String,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val mdPath: String? = null
)

@Immutable
@Entity(tableName = "habits")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String = "",
    val domains: String = "学习与成长",
    val frequency: String = "daily",
    val targetCount: Int = 1,
    val sourceDocumentId: Int? = null,
    val sourceInsightId: Int? = null,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val mdPath: String? = null,
    val primaryDomainId: String = "",
    val secondaryDomainIds: String = ""
)

@Immutable
@Entity(
    tableName = "habit_check_ins",
    indices = [
        Index(value = ["habitId", "date"], name = "idx_habit_check_ins_habit_date"),
        Index(value = ["date"], name = "idx_habit_check_ins_date")
    ]
)
data class HabitCheckInEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val habitId: Int,
    val date: String,
    val note: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Immutable
@Entity(
    tableName = "knowledge_links",
    indices = [
        Index(value = ["sourceType", "sourceId"], name = "idx_knowledge_links_source"),
        Index(value = ["targetType", "targetId"], name = "idx_knowledge_links_target")
    ]
)
data class KnowledgeLinkEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val sourceType: String,
    val sourceId: Int,
    val targetType: String,
    val targetId: Int,
    val relation: String,
    val sourcePath: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

@Immutable
@Entity(tableName = "life_domains")
data class LifeDomainEntity(
    @PrimaryKey val id: String,
    val name: String,
    val aliases: String = "",
    val sortOrder: Int = 0,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

@Immutable
@Entity(
    tableName = "daily_workspace_items",
    primaryKeys = ["date", "itemType", "itemId"]
)
data class DailyWorkspaceItemEntity(
    val date: String,
    val itemType: String,
    val itemId: Int,
    val isInWorkspace: Boolean = false,
    val sortOrder: Int = 0,
    val addedAt: Long = System.currentTimeMillis()
)
