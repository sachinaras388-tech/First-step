package com.firststep.app.data.tasks

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskCacheDao {
    @Query("SELECT * FROM open_task_cache ORDER BY createdAtMillis DESC")
    fun observeOpenTasks(): Flow<List<TaskCacheEntity>>

    @Query("DELETE FROM open_task_cache")
    suspend fun clearOpenTasks()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOpenTasks(tasks: List<TaskCacheEntity>)

    @Transaction
    suspend fun replaceOpenTasks(tasks: List<TaskCacheEntity>) {
        clearOpenTasks()
        if (tasks.isNotEmpty()) insertOpenTasks(tasks)
    }
}

@Database(entities = [TaskCacheEntity::class], version = 1, exportSchema = false)
abstract class TaskCacheDatabase : RoomDatabase() {
    abstract fun taskCacheDao(): TaskCacheDao
}
