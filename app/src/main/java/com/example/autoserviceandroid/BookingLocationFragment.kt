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
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BookingLocationFragment : Fragment() {

    private val viewModel: BookingViewModel by activityViewModels()
    private var selectedWorkshop: Workshop? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_booking_location, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupStepIndicator(view)
        setupRecyclerView(view)

        view.findViewById<View>(R.id.btnContinue).setOnClickListener {
            if (selectedWorkshop != null) {
                viewModel.setSelectedWorkshop(selectedWorkshop!!)
                findNavController().navigate(R.id.action_bookingLocationFragment_to_bookingConfirmationFragment)
            } else {
                Toast.makeText(requireContext(), "Silakan pilih bengkel terlebih dahulu", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupStepIndicator(view: View) {
        // Steps 1 & 2 completed
        view.findViewById<TextView>(R.id.tvStep1Num).setBackgroundResource(R.drawable.bg_step_active)
        view.findViewById<TextView>(R.id.tvStep1Num).text = "✓"
        view.findViewById<TextView>(R.id.tvStep2Num).setBackgroundResource(R.drawable.bg_step_active)
        view.findViewById<TextView>(R.id.tvStep2Num).text = "✓"
        
        // Step 3 active
        val tvStep3Num = view.findViewById<TextView>(R.id.tvStep3Num)
        val tvStep3Label = view.findViewById<TextView>(R.id.tvStep3Label)
        tvStep3Num.setBackgroundResource(R.drawable.bg_step_active)
        tvStep3Num.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
        tvStep3Label.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent_blue))
    }

    private fun setupRecyclerView(view: View) {
        val rvWorkshops = view.findViewById<RecyclerView>(R.id.rvWorkshops)
        rvWorkshops.layoutManager = LinearLayoutManager(requireContext())

        val dummyWorkshops = listOf(
            Workshop("1", "Bengkel Sejahtera Motor", "1.2 km", "4.8", "Jl. Ahmad Yani No. 12, Jakarta", R.drawable.bg_workshop),
            Workshop("2", "Bengkel AutoCare", "2.4 km", "4.6", "Jl. Sudirman No. 45, Jakarta", R.drawable.bg_workshop),
            Workshop("3", "Bengkel Prima Service", "3.1 km", "4.5", "Jl. Gatot Subroto No. 88, Jakarta", R.drawable.bg_workshop)
        )

        val adapter = WorkshopAdapter(dummyWorkshops) { workshop ->
            selectedWorkshop = workshop
        }
        rvWorkshops.adapter = adapter
    }
}


