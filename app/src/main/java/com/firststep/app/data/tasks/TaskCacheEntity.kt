package com.firststep.app.data.tasks

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.firebase.Timestamp

@Entity(tableName = "open_task_cache")
data class TaskCacheEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val budget: Double,
    val currency: String,
    val timeEstimateMinutes: Int,
    val deadline: String,
    val category: String,
    val postedBy: String,
    val postedByName: String,
    val createdAtMillis: Long?
) {
    fun toTask() = Task(
        id = id,
        title = title,
        description = description,
        budget = budget,
        currency = currency,
        timeEstimateMinutes = timeEstimateMinutes,
        deadline = deadline,
        category = category,
        postedBy = postedBy,
        postedByName = postedByName,
        status = TaskStatus.OPEN,
        createdAt = createdAtMillis?.let { Timestamp(it / 1_000, ((it % 1_000) * 1_000_000).toInt()) }
    )

    companion object {
        fun fromTask(task: Task) = TaskCacheEntity(
            id = task.id,
            title = task.title,
            description = task.description,
            budget = task.budget,
            currency = task.currency,
            timeEstimateMinutes = task.timeEstimateMinutes,
            deadline = task.deadline,
            category = task.category,
            postedBy = task.postedBy,
            postedByName = task.postedByName,
            createdAtMillis = task.createdAt?.toDate()?.time
        )
    }
}
