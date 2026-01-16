package com.example.tms17

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    private val const = "MyApp"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(const, "create")

        setContentView(R.layout.activity_main)
    }

    override fun onResume() {
        super.onResume()
        Log.i(const, "resume")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i(const, "restart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(const, "destroy")
    }

    override fun onStart() {
        super.onStart()
        Log.i(const, "start")
    }

    override fun onStop() {
        super.onStop()
        Log.i(const, "stop")
    }

    override fun onPause() {
        super.onPause()
        Log.i(const, "pause")
    }
}