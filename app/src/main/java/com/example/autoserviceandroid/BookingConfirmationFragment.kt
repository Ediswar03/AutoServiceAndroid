package com.example.autoserviceandroid

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

class BookingConfirmationFragment : Fragment() {

    private val viewModel: BookingViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_booking_confirmation, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupStepIndicator(view)
        observeData(view)

        view.findViewById<View>(R.id.btnConfirm).setOnClickListener {
            val intent = android.content.Intent(requireContext(), BookingSuccessActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }
    }

    private fun setupStepIndicator(view: View) {
        // Steps 1, 2, 3 completed
        view.findViewById<TextView>(R.id.tvStep1Num).setBackgroundResource(R.drawable.bg_step_active)
        view.findViewById<TextView>(R.id.tvStep1Num).text = "✓"
        view.findViewById<TextView>(R.id.tvStep2Num).setBackgroundResource(R.drawable.bg_step_active)
        view.findViewById<TextView>(R.id.tvStep2Num).text = "✓"
        view.findViewById<TextView>(R.id.tvStep3Num).setBackgroundResource(R.drawable.bg_step_active)
        view.findViewById<TextView>(R.id.tvStep3Num).text = "✓"
        
        // Step 4 active
        val tvStep4Num = view.findViewById<TextView>(R.id.tvStep4Num)
        val tvStep4Label = view.findViewById<TextView>(R.id.tvStep4Label)
        tvStep4Num.setBackgroundResource(R.drawable.bg_step_active)
        tvStep4Num.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
        tvStep4Label.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent_blue))
    }

    private fun observeData(view: View) {
        viewModel.selectedVehicle.observe(viewLifecycleOwner) {
            view.findViewById<TextView>(R.id.tvVehicleValue).text = it
        }
        viewModel.selectedService.observe(viewLifecycleOwner) {
            view.findViewById<TextView>(R.id.tvServiceValue).text = it
        }
        viewModel.selectedDate.observe(viewLifecycleOwner) { date ->
            viewModel.selectedTime.observe(viewLifecycleOwner) { time ->
                view.findViewById<TextView>(R.id.tvDateTimeValue).text = "$date - $time"
            }
        }
        viewModel.selectedWorkshop.observe(viewLifecycleOwner) {
            view.findViewById<TextView>(R.id.tvWorkshopValue).text = it?.name ?: "-"
        }
    }
}


