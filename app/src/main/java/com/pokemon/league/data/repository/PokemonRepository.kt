package com.pokemon.league.data.repository

import com.pokemon.league.data.ApiClient
import com.pokemon.league.data.model.Pokemon

class PokemonRepository {
    suspend fun getAvailablePokemon(): List<Pokemon> {
        val response = ApiClient.pokeApi.getPokemonList(limit = 151)
        return response.results.map { result ->
            val id = result.url.trimEnd('/').substringAfterLast('/').toInt()
            Pokemon(
                id = id,
                name = result.name.replaceFirstChar { it.uppercase() },
                spriteUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"
            )
        }
    }
}
