package com.example.autoserviceandroid

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HistoryViewModel : ViewModel() {

    private val allHistory = listOf(
        HistoryItem("AS-180524-003", "Selesai", "Servis Ringan", "Bengkel Sejahtera Motor", "18 Mei 2024", "Rp 80.000"),
        HistoryItem("AS-100524-002", "Selesai", "Ganti Oli", "Bengkel AutoCare", "10 Mei 2024", "Rp 60.000"),
        HistoryItem("AS-050524-001", "Dibatalkan", "Tune Up", "Bengkel Prima Service", "5 Mei 2024", "Rp 0")
    )

    private val _filteredHistory = MutableLiveData<List<HistoryItem>>(allHistory)
    val filteredHistory: LiveData<List<HistoryItem>> = _filteredHistory

    private val _currentFilter = MutableLiveData<String>("Semua")
    val currentFilter: LiveData<String> = _currentFilter

    fun setFilter(filterType: String) {
        _currentFilter.value = filterType
        if (filterType == "Semua") {
            _filteredHistory.value = allHistory
        } else {
            _filteredHistory.value = allHistory.filter { it.status == filterType }
        }
    }
}


