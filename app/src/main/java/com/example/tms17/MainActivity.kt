package com.example.tms17

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private val const = "MyApp"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(const, "create")
            setContentView(R.layout.activity_main)

            val button = findViewById<Button>(R.id.myButton)

            button.setOnClickListener {
                val intent = Intent(this, SecondActivity::class.java)
                startActivity(intent)
            }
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