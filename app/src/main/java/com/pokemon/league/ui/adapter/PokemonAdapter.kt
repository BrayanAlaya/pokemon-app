package com.pokemon.league.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.pokemon.league.R
import com.pokemon.league.data.model.Pokemon
import com.pokemon.league.databinding.ItemPokemonBinding

class PokemonAdapter(
    private val onTogglePokemon: (Pokemon) -> Unit
) : ListAdapter<Pokemon, PokemonAdapter.PokemonViewHolder>(PokemonDiffCallback()) {

    private val selectedIds = linkedSetOf<Int>()

    fun isSelected(pokemon: Pokemon): Boolean = selectedIds.contains(pokemon.id)

    fun getSelectedPokemon(): List<Pokemon> {
        return currentList.filter { selectedIds.contains(it.id) }
    }

    fun getSelectedCount(): Int = selectedIds.size

    fun canAddMore(): Boolean = selectedIds.size < MAX_TEAM_SIZE

    fun clearSelection() {
        selectedIds.clear()
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PokemonViewHolder {
        val binding = ItemPokemonBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PokemonViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PokemonViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PokemonViewHolder(
        private val binding: ItemPokemonBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(pokemon: Pokemon) {
            val selected = isSelected(pokemon)
            binding.pokemonName.text = pokemon.name
            Glide.with(binding.pokemonImage)
                .load(pokemon.spriteUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.pokemonImage)

            binding.toggleButton.text = binding.root.context.getString(
                if (selected) R.string.remove_from_team else R.string.add_to_team
            )
            binding.toggleButton.isEnabled = selected || canAddMore()

            binding.toggleButton.setOnClickListener {
                onTogglePokemon(pokemon)
            }
            binding.root.setOnClickListener {
                onTogglePokemon(pokemon)
            }
        }
    }

    fun togglePokemon(pokemon: Pokemon): Boolean {
        return if (selectedIds.contains(pokemon.id)) {
            selectedIds.remove(pokemon.id)
            notifyDataSetChanged()
            true
        } else if (canAddMore()) {
            selectedIds.add(pokemon.id)
            notifyDataSetChanged()
            true
        } else {
            false
        }
    }

    private class PokemonDiffCallback : DiffUtil.ItemCallback<Pokemon>() {
        override fun areItemsTheSame(oldItem: Pokemon, newItem: Pokemon): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Pokemon, newItem: Pokemon): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        const val MAX_TEAM_SIZE = 6
    }
}
