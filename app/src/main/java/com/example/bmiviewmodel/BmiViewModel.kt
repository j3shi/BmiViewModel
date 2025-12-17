package com.example.bmiviewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")
    val bmi: String
        get() {
            val weight = weightInput.toDoubleOrNull() ?: 0.0
            val height = heightInput.toDoubleOrNull() ?: 0.0
            return if (weight > 0 && height > 0) {
                String.format("%.1f", weight / (height * height))
            } else {
                "0.0"
            }
        }
}