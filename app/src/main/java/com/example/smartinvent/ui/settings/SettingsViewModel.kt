package com.example.smartinvent.ui.settings

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SettingsViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "Smart Invent - Xirenz Developer\nVersion 1.0.0"
    }
    val text: LiveData<String> = _text
}