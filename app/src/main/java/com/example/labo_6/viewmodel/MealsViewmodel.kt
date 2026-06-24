package com.example.labo_6.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.labo_6.data.model.Meals
import com.example.labo_6.data.remote.RetrofitInstance
import kotlinx.coroutines.launch

class MealsViewModel : ViewModel() {

    var meals by mutableStateOf<List<Meals>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun loadMeals() {

        viewModelScope.launch {

            isLoading = true

            try {

                meals = RetrofitInstance
                    .api
                    .getMeals()

            } catch (e: Exception) {

                e.printStackTrace()

            } finally {

                isLoading = false
            }
        }
    }
}