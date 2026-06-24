package com.example.labo_6.data.remote

import com.example.labo_6.data.model.Meals
import retrofit2.http.GET

interface ApiService {

    @GET("Meals")
    suspend fun getMeals(): List<Meals>
}