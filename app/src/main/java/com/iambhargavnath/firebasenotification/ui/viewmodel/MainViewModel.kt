package com.iambhargavnath.firebasenotification.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.iambhargavnath.firebasenotification.repository.FirebaseRepository
import com.iambhargavnath.firebasenotification.utils.ClipboardHelper
import com.iambhargavnath.firebasenotification.utils.SharedPrefManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: FirebaseRepository,
    private val sharedPrefManager: SharedPrefManager,
    private val clipboardHelper: ClipboardHelper
) : ViewModel() {

    private val _fcmToken = MutableStateFlow("Loading...")
    val fcmToken: StateFlow<String> = _fcmToken

    private fun getFcmToken() = viewModelScope.launch {
        try {
            val token = repository.getFcmToken()
            _fcmToken.value = token
            sharedPrefManager.saveFcmToken(token)
        } catch (e: Exception) {
            _fcmToken.value = e.message ?: "Error"
        }
    }

    fun onNotificationPermissionGranted() {
        getFcmToken()
    }

    private val _message = MutableSharedFlow<String>()
    val message = _message.asSharedFlow()

    fun copyInstallationId(id: String) {
        clipboardHelper.copy(
            label = "Installation ID",
            text = id
        )
        viewModelScope.launch {
            _message.emit("Installation ID copied to clipboard")
        }
    }

    fun copyFcmToken(token: String) {
        clipboardHelper.copy(
            label = "FCM Token",
            text = token
        )
        viewModelScope.launch {
            _message.emit("FCM Token copied to clipboard")
        }
    }
}