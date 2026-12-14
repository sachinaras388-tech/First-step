package com.firststep.app

import android.app.Application
import com.firststep.app.notifications.FirstStepAppNotificationChannel
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class FirstStepApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirstStepAppNotificationChannel.create(this)
    }
}
