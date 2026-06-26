package com.pokemon.league.data.repository

import com.pokemon.league.data.ApiClient
import com.pokemon.league.data.model.TrainerRequest
import com.pokemon.league.data.model.TrainerResponse

class TrainerRepository {
    suspend fun registerTrainer(name: String, pokemonNames: List<String>): TrainerResponse {
        val request = TrainerRequest(
            name = name.trim(),
            pokemon = pokemonNames.joinToString(",")
        )
        return ApiClient.mockApi.registerTrainer(request)
    }
}
