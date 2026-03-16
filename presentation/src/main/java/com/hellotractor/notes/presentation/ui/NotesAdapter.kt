package com.hellotractor.notes.presentation.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.hellotractor.notes.domain.models.Note
import com.hellotractor.notes.presentation.databinding.ItemNoteBinding
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.Padding
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import kotlin.time.ExperimentalTime


class NotesAdapter : ListAdapter<Note, NotesAdapter.ViewHolder>(NotesDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemNoteBinding.inflate(layoutInflater, parent, false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }


    class ViewHolder(val itemNoteBinding: ItemNoteBinding) : RecyclerView.ViewHolder(itemNoteBinding.root) {

        @OptIn(ExperimentalTime::class)
        fun bind(note: Note) {

            itemNoteBinding.noteTitle.text = note.title

            val instant = Instant.parse(note.dateCreated)
            val localDateTime = instant.toLocalDateTime(TimeZone.UTC)

            val customFormat = LocalDateTime.Format {
                day(padding = Padding.ZERO)
                char('/')
                monthNumber()
                char('/')
                year()
                char(' ')
                hour()
                char(':')
                minute()
                char(' ')
                amPmMarker("AM", "PM")
            }

            val formattedDate = localDateTime.format(customFormat)

            itemNoteBinding.noteCategory.text = note.type.name
            itemNoteBinding.noteCreatedDate.text = formattedDate
        }
    }

    class NotesDiffCallback : DiffUtil.ItemCallback<Note>() {
        override fun areItemsTheSame(oldItem: Note, newItem: Note): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Note, newItem: Note): Boolean {
            return oldItem == newItem
        }
    }

}