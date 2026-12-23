package com.example.made3d

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply {
            text = stringFromJNI()
            textSize = 22f
            gravity = Gravity.CENTER
        })
    }

    /** Implemented in C++: app/src/main/cpp/native-lib.cpp. */
    external fun stringFromJNI(): String

    companion object {
        init {
            // Loads libnative-lib.so, which the build compiles from app/src/main/cpp.
            System.loadLibrary("native-lib")
        }
    }
}
