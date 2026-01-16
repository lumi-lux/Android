package com.example.tms17

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.tms17.R.id.btnAddFragment
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var adapter: ViewPagerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewPager = findViewById(R.id.viewPager)
        adapter = ViewPagerAdapter(this)
        viewPager.adapter = adapter

        adapter.addFragment(ColorFragment.newInstance())

        val btnAdd: MaterialButton = findViewById(btnAddFragment)
        btnAdd.setOnClickListener {
            adapter.addFragment(ColorFragment.newInstance())
            viewPager.currentItem = adapter.itemCount - 1 // листаем к новому фрагменту
        }
    }
}