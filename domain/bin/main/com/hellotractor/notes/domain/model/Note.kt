package com.hellotractor.notes.domain.model

data class Note(
    val id: String,
    val title: String,
    val category: String,
    val dateCreated: Long,
    val content: String? = null
)
