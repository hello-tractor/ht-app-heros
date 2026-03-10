package com.hellotractor.notes.presentation.farms

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.hellotractor.notes.domain.models.Note
import com.hellotractor.notes.presentation.databinding.ItemFarmBinding

class FarmsAdapter : ListAdapter<Note, FarmsAdapter.FarmViewHolder>(FarmDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FarmViewHolder {
        val binding = ItemFarmBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FarmViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FarmViewHolder, position: Int) {
        val note = getItem(position)
        holder.bind(note)
    }

    class FarmViewHolder(private val binding: ItemFarmBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(note: Note) {
            binding.apply {
                tvFarmTitle.text = note.title
                tvFarmCategory.text = note.type.name
                val displayDate = note.dateCreated.substringBefore("T")
                tvFarmAuthorDate.text = "${note.author} • $displayDate"
                tvFarmContent.text = note.content
            }
        }
    }

    class FarmDiffCallback : DiffUtil.ItemCallback<Note>() {
        override fun areItemsTheSame(oldItem: Note, newItem: Note): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Note, newItem: Note): Boolean {
            return oldItem == newItem
        }
    }
}
