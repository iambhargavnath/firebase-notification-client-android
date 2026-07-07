package com.iambhargavnath.firebasenotification.utils

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class SharedPrefManager @Inject constructor(
    @ApplicationContext context: Context
) {

    private val prefs =
        context.getSharedPreferences(
            "app_preferences",
            Context.MODE_PRIVATE
        )

    companion object {
        private const val KEY_FCM_TOKEN = "fcm_token"
    }

    fun saveFcmToken(token: String) {
        prefs.edit().putString(KEY_FCM_TOKEN, token).apply()
    }

    fun getFcmToken(): String? {
        return prefs.getString(KEY_FCM_TOKEN, null)
    }

    fun clearFcmToken() {
        prefs.edit().remove(KEY_FCM_TOKEN).apply()
    }
}