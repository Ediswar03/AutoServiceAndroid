package com.example.autoserviceandroid

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HistoryFragment : Fragment() {

    private val viewModel: HistoryViewModel by viewModels()
    private lateinit var adapter: HistoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_history, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        adapter = HistoryAdapter(emptyList()) { historyItem ->
            val intent = Intent(requireContext(), HistoryDetailActivity::class.java)
            // intent.putExtra("HISTORY_ID", historyItem.id) // Pass ID if needed
            startActivity(intent)
        }

        val rvHistory = view.findViewById<RecyclerView>(R.id.rvHistory)
        rvHistory.layoutManager = LinearLayoutManager(requireContext())
        rvHistory.adapter = adapter

        viewModel.filteredHistory.observe(viewLifecycleOwner) { items ->
            adapter.updateData(items)
        }

        val tvTabSemua = view.findViewById<TextView>(R.id.tvTabSemua)
        val tvTabSelesai = view.findViewById<TextView>(R.id.tvTabSelesai)
        val tvTabDibatalkan = view.findViewById<TextView>(R.id.tvTabDibatalkan)

        val updateTabs = { activeTab: TextView ->
            listOf(tvTabSemua, tvTabSelesai, tvTabDibatalkan).forEach { tab ->
                if (tab == activeTab) {
                    tab.setBackgroundResource(R.drawable.bg_chip_active)
                    tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent_blue))
                    tab.setTypeface(null, Typeface.BOLD)
                } else {
                    tab.setBackgroundResource(R.drawable.bg_chip_inactive)
                    tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_grey))
                    tab.setTypeface(null, Typeface.NORMAL)
                }
            }
        }

        tvTabSemua.setOnClickListener {
            viewModel.setFilter("Semua")
            updateTabs(tvTabSemua)
        }
        tvTabSelesai.setOnClickListener {
            viewModel.setFilter("Selesai")
            updateTabs(tvTabSelesai)
        }
        tvTabDibatalkan.setOnClickListener {
            viewModel.setFilter("Dibatalkan")
            updateTabs(tvTabDibatalkan)
        }
    }
}


