package com.example.autoserviceandroid

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvAddVehicle).setOnClickListener {
            val intent = Intent(requireContext(), AddVehicleActivity::class.java)
            startActivity(intent)
        }

        view.findViewById<View>(R.id.llMenuAkun)?.setOnClickListener {
            startActivity(Intent(requireContext(), AccountActivity::class.java))
        }
        view.findViewById<View>(R.id.llMenuPayment)?.setOnClickListener {
            startActivity(Intent(requireContext(), PaymentMethodActivity::class.java))
        }
        view.findViewById<View>(R.id.llMenuAddress)?.setOnClickListener {
            startActivity(Intent(requireContext(), AddressActivity::class.java))
        }
        view.findViewById<View>(R.id.llMenuSettings)?.setOnClickListener {
            startActivity(Intent(requireContext(), SettingsActivity::class.java))
        }
        view.findViewById<View>(R.id.llMenuHelp)?.setOnClickListener {
            startActivity(Intent(requireContext(), HelpCenterActivity::class.java))
        }
        view.findViewById<View>(R.id.llMenuAbout)?.setOnClickListener {
            startActivity(Intent(requireContext(), AboutActivity::class.java))
        }
    }
}


