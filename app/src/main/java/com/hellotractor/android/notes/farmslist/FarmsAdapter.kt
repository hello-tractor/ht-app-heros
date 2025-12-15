package com.hellotractor.android.notes.farmslist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.hellotractor.android.notes.databinding.ItemFarmBinding
import com.hellotractor.notes.domain.models.Note

class FarmsAdapter :
    ListAdapter<Note, FarmsViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FarmsViewHolder {
        val binding = ItemFarmBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FarmsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FarmsViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Note>() {
            override fun areItemsTheSame(old: Note, new: Note) = old.id == new.id
            override fun areContentsTheSame(old: Note, new: Note) = old == new
        }
    }
}
