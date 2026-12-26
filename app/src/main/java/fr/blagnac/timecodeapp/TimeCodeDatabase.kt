package fr.blagnac.timecodeapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [TimeCode::class],
    version = 1,
    exportSchema = false
)
abstract class TimeCodeDatabase : RoomDatabase() {

    abstract fun timeCodeDao(): TimeCodeDao

    companion object {

        @Volatile
        private var INSTANCE: TimeCodeDatabase? = null

        fun getDatabase(context: Context): TimeCodeDatabase {

            return INSTANCE ?: synchronized(this) {

                Room.databaseBuilder(
                    context.applicationContext,
                    TimeCodeDatabase::class.java,
                    "timecode_database"
                ).build().also {
                    INSTANCE = it
                }
            }
        }
    }
}
