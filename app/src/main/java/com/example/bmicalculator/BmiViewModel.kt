package com.example.bmicalculator

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
        private set

    var weightInput by mutableStateOf("")
        private set

    val bmi: Float
        get() {
            val height = heightInput.toFloatOrNull() ?: 0.0f
            val weight = weightInput.toIntOrNull() ?: 0

            return if (height > 0 && weight > 0) {
                weight / (height * height)
            } else {
                0.0f
            }
        }

    fun updateHeight(newHeight: String) {
        heightInput = newHeight.replace(',', '.')
    }

    fun updateWeight(newWeight: String) {
        weightInput = newWeight.replace(',', '.')
    }
}