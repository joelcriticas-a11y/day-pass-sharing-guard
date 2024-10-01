package com.example.cowork.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("day-pass-sharing-guard", "engine ready=$ok ($message)") }
    }
}
