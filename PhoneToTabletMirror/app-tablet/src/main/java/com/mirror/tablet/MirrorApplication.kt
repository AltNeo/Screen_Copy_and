package com.mirror.tablet

import android.app.Application
// import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

// @HiltAndroidApp
class MirrorApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        Timber.d("Tablet MirrorApplication initialized")
    }
}
