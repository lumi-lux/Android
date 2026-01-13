package com.example.tms17

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val imageView = findViewById<ImageView>(R.id.imageView)
        imageView.apply {
            contentDescription = "Изображение из ресурсов"
            imageView.setImageResource(R.drawable.domik)
        }
    }
}

