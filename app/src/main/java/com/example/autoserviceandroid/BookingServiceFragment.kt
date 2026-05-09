package com.example.autoserviceandroid

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController

class BookingServiceFragment : Fragment() {

    private val viewModel: BookingViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_booking_service, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupStepIndicator(view)
        setupVehicleSelection(view)
        setupServiceSelection(view)

        view.findViewById<View>(R.id.btnContinue).setOnClickListener {
            findNavController().navigate(R.id.action_bookingServiceFragment_to_bookingTimeFragment)
        }
    }

    private fun setupStepIndicator(view: View) {
        val tvStep1Num = view.findViewById<TextView>(R.id.tvStep1Num)
        val tvStep1Label = view.findViewById<TextView>(R.id.tvStep1Label)

        tvStep1Num.setBackgroundResource(R.drawable.bg_step_active)
        tvStep1Num.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
        tvStep1Label.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent_blue))
    }

    private fun setupVehicleSelection(view: View) {
        val btnMotor = view.findViewById<LinearLayout>(R.id.btnMotor)
        val btnMobil = view.findViewById<LinearLayout>(R.id.btnMobil)

        btnMotor.setOnClickListener {
            viewModel.setSelectedVehicle("Motor")
            updateVehicleUI(btnMotor, btnMobil)
        }

        btnMobil.setOnClickListener {
            viewModel.setSelectedVehicle("Mobil")
            updateVehicleUI(btnMobil, btnMotor)
        }
    }

    private fun updateVehicleUI(selected: LinearLayout, unselected: LinearLayout) {
        selected.setBackgroundResource(R.drawable.bg_card_selected)
        unselected.setBackgroundResource(R.drawable.bg_edittext)
        
        // Find text views and update color
        (selected.getChildAt(1) as? TextView)?.setTextColor(ContextCompat.getColor(requireContext(), R.color.primary_blue))
        (unselected.getChildAt(1) as? TextView)?.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_dark))
    }

    private fun setupServiceSelection(view: View) {
        val clService1 = view.findViewById<View>(R.id.clService1)
        val clService2 = view.findViewById<View>(R.id.clService2)
        val rb1 = view.findViewById<RadioButton>(R.id.rbService1)
        val rb2 = view.findViewById<RadioButton>(R.id.rbService2)

        clService1.setOnClickListener { 
            rb1.isChecked = true
            viewModel.setSelectedService("Servis Ringan")
            updateServiceUI(clService1, clService2)
        }
        
        clService2.setOnClickListener { 
            rb2.isChecked = true
            viewModel.setSelectedService("Ganti Oli")
            updateServiceUI(clService2, clService1)
        }
    }

    private fun updateServiceUI(selected: View, unselected: View) {
        selected.setBackgroundResource(R.drawable.bg_card_selected)
        unselected.setBackgroundResource(R.drawable.bg_edittext)
    }
}


