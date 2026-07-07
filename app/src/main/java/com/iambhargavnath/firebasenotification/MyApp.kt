package com.iambhargavnath.firebasenotification

import android.app.Application
import com.iambhargavnath.firebasenotification.notification.NotificationChannels
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MyApp : Application() {

    override fun onCreate() {
        super.onCreate()

        NotificationChannels.create(this)
    }
}