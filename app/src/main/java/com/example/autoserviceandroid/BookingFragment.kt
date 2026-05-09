package com.example.autoserviceandroid

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton

class BookingFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_booking, container, false)

        view.findViewById<FloatingActionButton>(R.id.fabNewBooking).setOnClickListener {
            val intent = Intent(requireContext(), BookingFlowActivity::class.java)
            startActivity(intent)
        }

        view.findViewById<View>(R.id.btnViewDetail).setOnClickListener {
            val intent = Intent(requireContext(), ServiceTrackingActivity::class.java)
            startActivity(intent)
        }

        return view
    }
}


