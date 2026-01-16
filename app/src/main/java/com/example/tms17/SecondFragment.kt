package com.example.tms17

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import kotlin.apply

class SecondFragment : Fragment(R.layout.fragment_second) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnSendResult = view.findViewById<Button>(R.id.btnSendResult)

        btnSendResult.setOnClickListener {

            val bundle = Bundle().apply {
                putString("resultKey", "Привет из SecondFragment 👋")
            }

            parentFragmentManager.setFragmentResult(
                "requestKey",
                bundle
            )

            findNavController().popBackStack()
        }
    }
}