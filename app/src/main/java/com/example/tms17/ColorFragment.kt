package com.example.tms17

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import kotlin.random.Random

class ColorFragment : Fragment(R.layout.fragment_color) {

    companion object {
        fun newInstance(): ColorFragment {
            return ColorFragment()
        }
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val randomColor = Color.rgb(
            Random.nextInt(256),
            Random.nextInt(256),
            Random.nextInt(256)
        )
        view.setBackgroundColor(randomColor)
    }
}