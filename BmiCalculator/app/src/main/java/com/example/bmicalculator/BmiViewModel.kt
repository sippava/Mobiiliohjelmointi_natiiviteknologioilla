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

    val bmi: Float?
        get() {
            val height = heightInput.replace(',', '.').toFloatOrNull()
            val weight = weightInput.replace(',', '.').toFloatOrNull()

            if (height == null || weight == null || height <= 0f || weight <= 0f) {
                return null
            }
            return weight / (height * height)
        }

    fun onHeightChange(newHeight: String) {
        heightInput = newHeight
    }

    fun onWeightChange(newWeight: String) {
        weightInput = newWeight
    }
}