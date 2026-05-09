package com.example.autoserviceandroid

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class BookingViewModel : ViewModel() {
    private val _selectedVehicle = MutableLiveData<String>("Motor")
    val selectedVehicle: LiveData<String> = _selectedVehicle

    private val _selectedService = MutableLiveData<String>("Servis Ringan")
    val selectedService: LiveData<String> = _selectedService

    private val _selectedDate = MutableLiveData<String>("22 Mei")
    val selectedDate: LiveData<String> = _selectedDate

    private val _selectedTime = MutableLiveData<String>("10:00")
    val selectedTime: LiveData<String> = _selectedTime

    private val _selectedWorkshop = MutableLiveData<Workshop?>()
    val selectedWorkshop: LiveData<Workshop?> = _selectedWorkshop

    fun setSelectedVehicle(vehicle: String) {
        _selectedVehicle.value = vehicle
    }

    fun setSelectedService(service: String) {
        _selectedService.value = service
    }

    fun setSelectedDate(date: String) {
        _selectedDate.value = date
    }

    fun setSelectedTime(time: String) {
        _selectedTime.value = time
    }

    fun setSelectedWorkshop(workshop: Workshop) {
        _selectedWorkshop.value = workshop
    }
}


