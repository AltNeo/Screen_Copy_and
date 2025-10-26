package com.mirror.tablet.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.mirror.tablet.R
// import dagger.hilt.android.AndroidEntryPoint
import timber.log.Timber

// @AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Timber.d("Tablet MainActivity created")
    }
}
