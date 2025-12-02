package com.hellotractor.notes.domain.model

data class Note(
    val id: String,
    val title: String,
    val content: String,
    val dateCreated: Long,
    val category: String
)
