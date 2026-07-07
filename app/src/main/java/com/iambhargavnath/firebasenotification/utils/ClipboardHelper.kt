package com.iambhargavnath.firebasenotification.utils

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class ClipboardHelper @Inject constructor(
    @param:ApplicationContext
    private val context: Context
) {

    fun copy(
        label: String,
        text: String
    ) {
        val clipboard = context.getSystemService(
            ClipboardManager::class.java
        )

        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
    }
}