package com.firststep.app.data.tasks

import com.google.firebase.Timestamp
import com.google.firebase.firestore.IgnoreExtraProperties

@IgnoreExtraProperties
data class Task(
    var id: String = "",
    var title: String = "",
    var description: String = "",
    var budget: Double = 0.0,
    var currency: String = "INR",
    var timeEstimateMinutes: Int = 0,
    var deadline: String = "",
    var category: String = "",
    var postedBy: String = "",
    var postedByName: String = "",
    var acceptedBy: String? = null,
    var status: String = TaskStatus.OPEN,
    var createdAt: Timestamp? = null,
    var submittedAnswer: String? = null,
    var qualityCheckPassed: Boolean? = null,
    var completedAt: Timestamp? = null
)

object TaskStatus {
    const val OPEN = "open"
    const val ACCEPTED = "accepted"
    const val SUBMITTED = "submitted"
    const val COMPLETED = "completed"
}

object TaskCategories {
    val all = listOf("Design", "Code", "Writing", "Marketing", "Video", "Data", "Other")
}
