package com.pokemon.league

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.pokemon.league.data.ApiClient
import com.pokemon.league.data.repository.PokemonRepository
import com.pokemon.league.data.repository.TrainerRepository
import com.pokemon.league.databinding.ActivityMainBinding
import com.pokemon.league.ui.adapter.PokemonAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var pokemonAdapter: PokemonAdapter

    private val pokemonRepository = PokemonRepository()
    private val trainerRepository = TrainerRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupRegisterButton()
        loadPokemonCatalog()
    }

    private fun setupRecyclerView() {
        pokemonAdapter = PokemonAdapter { pokemon ->
            val added = pokemonAdapter.togglePokemon(pokemon)
            if (!added && !pokemonAdapter.isSelected(pokemon)) {
                Toast.makeText(this, R.string.error_team_full, Toast.LENGTH_SHORT).show()
            }
            updateTeamCount()
        }

        binding.pokemonRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = pokemonAdapter
        }
    }

    private fun setupRegisterButton() {
        binding.registerButton.setOnClickListener {
            registerTrainer()
        }
    }

    private fun updateTeamCount() {
        val count = pokemonAdapter.getSelectedCount()
        binding.teamCountText.text = getString(R.string.team_count, count)
    }

    private fun loadPokemonCatalog() {
        binding.loadingProgress.visibility = View.VISIBLE
        binding.registerButton.isEnabled = false

        lifecycleScope.launch {
            try {
                val pokemonList = pokemonRepository.getAvailablePokemon()
                pokemonAdapter.submitList(pokemonList)
            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    R.string.error_loading_pokemon,
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                binding.loadingProgress.visibility = View.GONE
                binding.registerButton.isEnabled = true
            }
        }
    }

    private fun registerTrainer() {
        val trainerName = binding.trainerNameInput.text?.toString()?.trim().orEmpty()
        if (trainerName.isEmpty()) {
            binding.nameInputLayout.error = getString(R.string.error_name_required)
            return
        }
        binding.nameInputLayout.error = null

        val selectedPokemon = pokemonAdapter.getSelectedPokemon()
        if (selectedPokemon.isEmpty()) {
            Toast.makeText(this, R.string.error_team_empty, Toast.LENGTH_SHORT).show()
            return
        }

        if (selectedPokemon.size > PokemonAdapter.MAX_TEAM_SIZE) {
            Toast.makeText(this, R.string.error_team_full, Toast.LENGTH_SHORT).show()
            return
        }

        if (!ApiClient.isMockApiConfigured()) {
            Toast.makeText(this, R.string.error_mockapi_not_configured, Toast.LENGTH_LONG).show()
            return
        }

        binding.registerButton.isEnabled = false

        lifecycleScope.launch {
            try {
                trainerRepository.registerTrainer(
                    name = trainerName,
                    pokemonNames = selectedPokemon.map { it.name }
                )
                Toast.makeText(
                    this@MainActivity,
                    R.string.success_registered,
                    Toast.LENGTH_LONG
                ).show()
                binding.trainerNameInput.text?.clear()
                pokemonAdapter.clearSelection()
                updateTeamCount()
            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    getString(R.string.error_registering) + ": ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                binding.registerButton.isEnabled = true
            }
        }
    }
}
