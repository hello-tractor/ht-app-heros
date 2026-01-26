package com.hellotractor.android.notes.ui.farms

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.hellotractor.android.notes.databinding.ItemFarmBinding
import com.hellotractor.notes.domain.models.Note
import java.text.SimpleDateFormat
import java.util.*

class FarmsAdapter(var listener: FarmListListener) :  ListAdapter<Note, FarmsAdapter.FarmViewHolder>(FarmDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FarmViewHolder {
        val binding = ItemFarmBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FarmViewHolder(binding,listener)
    }

    override fun onBindViewHolder(holder: FarmViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class FarmViewHolder(
        private val binding: ItemFarmBinding,
        private  val listener: FarmListListener
    ) : RecyclerView.ViewHolder(binding.root) {

        private val dateFormatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        private val parseFormatter = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())

        fun bind(note: Note) {
            binding.apply {
                textViewFarmName.text = note.title
                textViewCategory.text = note.type.name // type instead of category

                // Parse dateCreated string to Date
                textViewDate.text = try {
                    val date = parseFormatter.parse(note.dateCreated)
                    dateFormatter.format(date!!)
                } catch (e: Exception) {
                    note.dateCreated
                }

                // Show content if available
                textViewDescription.text = note.content
            }
            binding.root.setOnClickListener {
                val farmId = note.id
                listener.onFarmSelected(farmId)
            }
        }
    }

    private class FarmDiffCallback : DiffUtil.ItemCallback<Note>() {
        override fun areItemsTheSame(oldItem: Note, newItem: Note): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Note, newItem: Note): Boolean =
            oldItem == newItem
    }
}
