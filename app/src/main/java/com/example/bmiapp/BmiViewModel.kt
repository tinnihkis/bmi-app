package com.example.bmiapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {


    var height by mutableStateOf("")
        private set
    var weight by mutableStateOf("")
        private set

    fun onWeightChange(newWeight: String) {
        weight = newWeight
    }

    fun onHeightChange(newHeight: String) {
        height = newHeight
    }

    val bmi: Double
        get() {
            val w = weight.replace(',', '.').toDoubleOrNull() ?: return 0.0
            val h = height.replace(',', '.').toDoubleOrNull() ?: return 0.0

            if (h <= 0.0) return 0.0

            return w / (h * h)
        }
}