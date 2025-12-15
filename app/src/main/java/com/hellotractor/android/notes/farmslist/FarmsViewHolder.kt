package com.hellotractor.android.notes.farmslist

import androidx.recyclerview.widget.RecyclerView
import com.hellotractor.android.notes.databinding.ItemFarmBinding
import com.hellotractor.notes.domain.models.Note
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class FarmsViewHolder(
    private val binding: ItemFarmBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(note: Note) {
        binding.title.text = note.title
        binding.category.text = note.type.name
        val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy").withZone(ZoneId.systemDefault())
        binding.date.text = formatter.format(Instant.parse(note.dateCreated))

        val color = when (note.type) {
            Note.NoteType.IMPORTANT -> R.color.category_important
            Note.NoteType.NORMAL -> R.color.category_normal
            Note.NoteType.PRIVATE -> R.color.category_private
        }
        binding.category.setTextColor(binding.root.context.getColor(color))
    }
}
