package com.iambhargavnath.firebasenotification.repository

import com.google.firebase.messaging.FirebaseMessaging
import jakarta.inject.Inject
import kotlinx.coroutines.tasks.await

class FirebaseRepository @Inject constructor() {

    suspend fun getFcmToken(): String {
        return FirebaseMessaging.getInstance().token.await()
    }

    suspend fun deleteToken() {
        FirebaseMessaging.getInstance().deleteToken().await()
    }
}