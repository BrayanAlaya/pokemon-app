package com.pokemon.league.data.api

import com.pokemon.league.data.model.TrainerRequest
import com.pokemon.league.data.model.TrainerResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface MockApiService {
    @POST("trainers")
    suspend fun registerTrainer(@Body trainer: TrainerRequest): TrainerResponse
}
