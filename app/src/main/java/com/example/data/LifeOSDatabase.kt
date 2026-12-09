package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        DocumentEntity::class,
        InsightEntity::class,
        LearningTaskEntity::class,
        CoachingMessageEntity::class,
        DailyCheckInEntity::class,
        HabitEntity::class,
        HabitCheckInEntity::class,
        KnowledgeLinkEntity::class,
        LifeDomainEntity::class,
        DailyWorkspaceItemEntity::class,
        StudyArtifactEntity::class
    ],
    version = 9,
    exportSchema = false
)
abstract class LifeOSDatabase : RoomDatabase() {

    abstract fun lifeOSDao(): LifeOSDao

    companion object {
        @Volatile
        private var INSTANCE: LifeOSDatabase? = null

        private val MIGRATION_5_6 = object : Migration(5, 6) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE documents ADD COLUMN mdPath TEXT")
                db.execSQL("ALTER TABLE documents ADD COLUMN sourceLabel TEXT")
                db.execSQL("ALTER TABLE documents ADD COLUMN status TEXT NOT NULL DEFAULT 'active'")
                db.execSQL("ALTER TABLE insights ADD COLUMN mdPath TEXT")
                db.execSQL("ALTER TABLE insights ADD COLUMN sourceLabel TEXT")
                db.execSQL("ALTER TABLE learning_tasks ADD COLUMN domains TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE learning_tasks ADD COLUMN priority INTEGER NOT NULL DEFAULT 2")
                db.execSQL("ALTER TABLE learning_tasks ADD COLUMN estimatedMinutes INTEGER NOT NULL DEFAULT 10")
                db.execSQL("ALTER TABLE learning_tasks ADD COLUMN mdPath TEXT")
                db.execSQL("ALTER TABLE daily_check_ins ADD COLUMN mdPath TEXT")
                db.execSQL("CREATE TABLE IF NOT EXISTS habits (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, title TEXT NOT NULL, description TEXT NOT NULL, domains TEXT NOT NULL, frequency TEXT NOT NULL, targetCount INTEGER NOT NULL, sourceDocumentId INTEGER, sourceInsightId INTEGER, isActive INTEGER NOT NULL, createdAt INTEGER NOT NULL, mdPath TEXT)")
                db.execSQL("CREATE TABLE IF NOT EXISTS habit_check_ins (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, habitId INTEGER NOT NULL, date TEXT NOT NULL, note TEXT NOT NULL, createdAt INTEGER NOT NULL)")
                db.execSQL("CREATE TABLE IF NOT EXISTS knowledge_links (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, sourceType TEXT NOT NULL, sourceId INTEGER NOT NULL, targetType TEXT NOT NULL, targetId INTEGER NOT NULL, relation TEXT NOT NULL, sourcePath TEXT, createdAt INTEGER NOT NULL)")
            }
        }

        private val MIGRATION_6_7 = object : Migration(6, 7) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE documents ADD COLUMN primaryDomainId TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE documents ADD COLUMN secondaryDomainIds TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE insights ADD COLUMN primaryDomainId TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE insights ADD COLUMN secondaryDomainIds TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE learning_tasks ADD COLUMN primaryDomainId TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE learning_tasks ADD COLUMN secondaryDomainIds TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE habits ADD COLUMN primaryDomainId TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE habits ADD COLUMN secondaryDomainIds TEXT NOT NULL DEFAULT ''")
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS life_domains (" +
                        "id TEXT NOT NULL PRIMARY KEY, name TEXT NOT NULL, aliases TEXT NOT NULL, " +
                        "sortOrder INTEGER NOT NULL, isActive INTEGER NOT NULL, createdAt INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS daily_workspace_items (" +
                        "date TEXT NOT NULL, itemType TEXT NOT NULL, itemId INTEGER NOT NULL, " +
                        "isInWorkspace INTEGER NOT NULL, sortOrder INTEGER NOT NULL, addedAt INTEGER NOT NULL, " +
                        "PRIMARY KEY(date, itemType, itemId))"
                )
                val now = System.currentTimeMillis()
                LifeDomainDefaults.domains.forEach { domain ->
                    db.execSQL(
                        "INSERT OR IGNORE INTO life_domains(id,name,aliases,sortOrder,isActive,createdAt) VALUES(?,?,?,?,?,?)",
                        arrayOf(domain.id, domain.name, domain.aliases, domain.sortOrder, if (domain.isActive) 1 else 0, now)
                    )
                }
            }
        }

        private val MIGRATION_7_8 = object : Migration(7, 8) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE documents ADD COLUMN sourceAttachmentPath TEXT")
                db.execSQL("ALTER TABLE documents ADD COLUMN sourceMimeType TEXT")
                db.execSQL("ALTER TABLE documents ADD COLUMN sourceSha256 TEXT")
                db.execSQL("ALTER TABLE documents ADD COLUMN sourceParseVersion INTEGER NOT NULL DEFAULT 1")
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS study_artifacts (" +
                        "sourceDocumentId INTEGER NOT NULL PRIMARY KEY, sourceAttachmentPath TEXT NOT NULL, " +
                        "sourceDigest TEXT NOT NULL, mindmapMarkdownPath TEXT, reviewHtmlPath TEXT, " +
                        "status TEXT NOT NULL, coveragePercent INTEGER NOT NULL, missingSourceAnchors TEXT NOT NULL, " +
                        "sourceIndex TEXT NOT NULL, errorMessage TEXT, createdAt INTEGER NOT NULL, updatedAt INTEGER NOT NULL)"
                )
            }
        }

        internal val MIGRATION_8_9 = object : Migration(8, 9) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_documents_createdAt ON documents(createdAt)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_documents_mdPath ON documents(mdPath)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_insights_documentId ON insights(documentId)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_insights_createdAt ON insights(createdAt)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_learning_tasks_completed_due ON learning_tasks(isCompleted, dueDate)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_learning_tasks_linkedDocId ON learning_tasks(linkedDocId)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_coaching_messages_doc_created ON coaching_messages(documentId, createdAt)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_daily_check_ins_date ON daily_check_ins(date)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_habit_check_ins_habit_date ON habit_check_ins(habitId, date)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_habit_check_ins_date ON habit_check_ins(date)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_knowledge_links_source ON knowledge_links(sourceType, sourceId)")
                db.execSQL("CREATE INDEX IF NOT EXISTS idx_knowledge_links_target ON knowledge_links(targetType, targetId)")
            }
        }

        private val WAL_PERF_CALLBACK = object : Callback() {
            override fun onOpen(db: SupportSQLiteDatabase) {
                super.onOpen(db)
                runCatching {
                    db.query("PRAGMA synchronous = NORMAL").use { it.moveToFirst() }
                    db.query("PRAGMA temp_store = MEMORY").use { it.moveToFirst() }
                    db.query("PRAGMA cache_size = -8000").use { it.moveToFirst() }
                }
            }
        }

        fun getDatabase(context: Context): LifeOSDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LifeOSDatabase::class.java,
                    "life_os_database"
                )
                    .setJournalMode(JournalMode.WRITE_AHEAD_LOGGING)
                    .addCallback(WAL_PERF_CALLBACK)
                    .addMigrations(MIGRATION_5_6, MIGRATION_6_7, MIGRATION_7_8, MIGRATION_8_9)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
