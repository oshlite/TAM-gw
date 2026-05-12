package com.example.utptam.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class  HomeViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "Halo, Neng Farida"
    }
    val text: LiveData<String> = _text
}
