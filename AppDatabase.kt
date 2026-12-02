package uz.ttpu.notetakingapp

import android.content.Context
import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RenameColumn
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.AutoMigrationSpec

@Database(
    entities = [Note::class],
    version = 3,
    exportSchema = true,
     autoMigrations = [AutoMigration(from = 2, to = 3, spec = AppDatabase.RenameBodyToContent::class)]
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    @RenameColumn(tableName = "notes", fromColumnName = "body", toColumnName = "content")
    class RenameBodyToContent : AutoMigrationSpec

    abstract fun noteDao(): NoteDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext, AppDatabase::class.java, "notes.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
    }
}