# Firebase Notification Client (Android)

An Android application built with **Jetpack Compose** that integrates with **Firebase Cloud Messaging (FCM)** to receive push notifications sent from the Spring Boot server.

## 🚀 Features

* Receive Firebase Cloud Messaging (FCM) push notifications
* Request notification permission (Android 13+)
* Retrieve and display the device's FCM registration token
* Works with the Spring Boot Notification Server
* Built using Jetpack Compose and Kotlin

---

## 🛠️ Tech Stack

* Kotlin
* Jetpack Compose
* Android SDK
* Firebase Cloud Messaging (FCM)
* AndroidX
* Material 3

---

## ⚙️ Prerequisites

Before running the application, ensure you have:

* Android Studio (Latest Version)
* Android SDK
* Firebase Project
* A physical Android device or emulator with Google Play Services

---

## 📥 Clone the Repository

```bash
git clone https://github.com/iambhargavnath/firebase-notification-client-android.git

cd firebase-notification-client-android
```

---

## 🔥 Firebase Setup

1. Create a Firebase project.
2. Register your Android application.
3. Download the `google-services.json` file.
4. Place it inside the `app/` module.
5. Enable **Firebase Cloud Messaging**.

---

## ▶️ Run the Application

1. Open the project in Android Studio.
2. Sync the Gradle files.
3. Run the app on an emulator or physical device.
4. Grant the notification permission (Android 13+).
5. Copy the generated FCM token.
6. Use the token when calling the Spring Boot notification API.

---

## 📡 Testing Notifications

Send a request to the Spring Boot server:

**POST** `/notifications/send`

Example request:

```json
{
  "token": "<DEVICE_FCM_TOKEN>",
  "title": "Hello",
  "body": "Notification from Spring Boot"
}
```

Once the request succeeds, the notification will appear on the Android device.

---

## 🖥️ Backend Server

The backend API used by this application is available here:

**Repository:** https://github.com/iambhargavnath/firebase-notification-server-springboot

---

## 📌 Related Projects

| Project            | Repository                                                                |
| ------------------ | ------------------------------------------------------------------------- |
| Android Client     | https://github.com/iambhargavnath/firebase-notification-client-android    |
| Spring Boot Server | https://github.com/iambhargavnath/firebase-notification-server-springboot |

---

## 📄 License

This project is created for learning and demonstration purposes.
