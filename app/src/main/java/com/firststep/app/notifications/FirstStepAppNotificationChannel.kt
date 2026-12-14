package com.firststep.app.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object FirstStepAppNotificationChannel {
    const val ID = "firststep_updates"

    fun create(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val channel = NotificationChannel(
            ID,
            "FirstStep updates",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Task and portfolio review updates"
        }
        context.getSystemService(NotificationManager::class.java)
            .createNotificationChannel(channel)
    }
}
