package com.myfirstsmartphone

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase

@Entity(tableName = "block_logs")
data class BlockLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val appName: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Dao
interface BlockLogDao {
    @Insert
    suspend fun insert(log: BlockLog)

    @Query("SELECT * FROM block_logs ORDER BY timestamp DESC")
    suspend fun getAllLogs(): List<BlockLog>
}

@Database(entities = [BlockLog::class], version = 1)
abstract class BlockDatabase : RoomDatabase() {
    abstract fun blockLogDao(): BlockLogDao

    companion object {
        @Volatile private var INSTANCE: BlockDatabase? = null
        fun getDatabase(context: Context): BlockDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BlockDatabase::class.java,
                    "block_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}