package com.pokemon.league.data.model

import com.google.gson.annotations.SerializedName

data class TrainerRequest(
    val name: String,
    val pokemon: String
)

data class TrainerResponse(
    val id: String? = null,
    val name: String,
    val pokemon: String,
    @SerializedName("createdAt")
    val createdAt: String? = null
)
