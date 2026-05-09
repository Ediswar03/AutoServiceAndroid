package com.example.autoserviceandroid

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController

class BookingTimeFragment : Fragment() {

    private val viewModel: BookingViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_booking_time, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupStepIndicator(view)
        setupDateSelection(view)
        setupTimeSelection(view)

        view.findViewById<View>(R.id.btnContinue).setOnClickListener {
            findNavController().navigate(R.id.action_bookingTimeFragment_to_bookingLocationFragment)
        }
    }

    private fun setupStepIndicator(view: View) {
        // Step 1 completed
        view.findViewById<TextView>(R.id.tvStep1Num).setBackgroundResource(R.drawable.bg_step_active)
        view.findViewById<TextView>(R.id.tvStep1Num).text = "✓"
        
        // Step 2 active
        val tvStep2Num = view.findViewById<TextView>(R.id.tvStep2Num)
        val tvStep2Label = view.findViewById<TextView>(R.id.tvStep2Label)
        tvStep2Num.setBackgroundResource(R.drawable.bg_step_active)
        tvStep2Num.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
        tvStep2Label.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent_blue))
    }

    private fun setupDateSelection(view: View) {
        val date1 = view.findViewById<View>(R.id.date1)
        val date2 = view.findViewById<View>(R.id.date2)

        date1.setOnClickListener {
            viewModel.setSelectedDate("21 Mei")
            updateDateUI(date1, date2)
        }

        date2.setOnClickListener {
            viewModel.setSelectedDate("22 Mei")
            updateDateUI(date2, date1)
        }
    }

    private fun updateDateUI(selected: View, unselected: View) {
        selected.setBackgroundResource(R.drawable.bg_blue_rounded)
        unselected.setBackgroundResource(R.drawable.bg_white_stroke_rounded)
        
        // Update text colors (simplification)
        if (selected is ViewGroup) {
            for (i in 0 until selected.childCount) {
                (selected.getChildAt(i) as? TextView)?.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
            }
        }
        if (unselected is ViewGroup) {
            for (i in 0 until unselected.childCount) {
                (unselected.getChildAt(i) as? TextView)?.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_dark))
            }
        }
    }

    private fun setupTimeSelection(view: View) {
        val time08 = view.findViewById<TextView>(R.id.time08)
        val time10 = view.findViewById<TextView>(R.id.time10)

        time08.setOnClickListener {
            viewModel.setSelectedTime("08:00")
            updateTimeUI(time08, time10)
        }

        time10.setOnClickListener {
            viewModel.setSelectedTime("10:00")
            updateTimeUI(time10, time08)
        }
    }

    private fun updateTimeUI(selected: TextView, unselected: TextView) {
        selected.setBackgroundResource(R.drawable.bg_blue_rounded)
        selected.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
        
        unselected.setBackgroundResource(R.drawable.bg_white_stroke_rounded)
        unselected.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_dark))
    }
}


