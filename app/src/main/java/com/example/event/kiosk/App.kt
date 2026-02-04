package com.example.event.kiosk

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("event-entry-tablet", "engine ready=$ok ($message)") }
    }
}
