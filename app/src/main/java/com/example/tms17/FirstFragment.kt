package com.example.tms17

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class FirstFragment : Fragment(R.layout.fragment_first) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnOpenSecond = view.findViewById<Button>(R.id.btnOpenSecond)

        parentFragmentManager.setFragmentResultListener(
            "requestKey",
            viewLifecycleOwner
        ) { _, bundle ->
            val result = bundle.getString("resultKey")
            tvResult.text = result
        }

        btnOpenSecond.setOnClickListener {
            findNavController().navigate(
                R.id.action_firstFragment_to_secondFragment
            )
        }
    }
}