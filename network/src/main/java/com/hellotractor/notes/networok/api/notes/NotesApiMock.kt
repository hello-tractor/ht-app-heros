package com.hellotractor.notes.networok.api.notes

import com.hellotractor.notes.networok.api.notes.models.NoteResponse

fun mockNotesApi(): List<NoteResponse> = listOf(
    NoteResponse(
        id = 1L,
        title = "First Note",
        dateCreated = "2024-01-01T10:00:00Z",
        author = "Alice",
        content = "This is the content of the first note.",
        comments = listOf("Great note!", "Very informative."),
        tags = listOf("personal", "work"),
        type = com.hellotractor.notes.networok.api.notes.models.NoteTypeResponse.IMPORTANT
    ),
    NoteResponse(
        id = 2L,
        title = "Second Note",
        dateCreated = "2024-02-15T14:30:00Z",
        author = "Bob",
        content = "This is the content of the second note.",
        comments = listOf("Thanks for sharing."),
        tags = listOf("ideas"),
        type = com.hellotractor.notes.networok.api.notes.models.NoteTypeResponse.NORMAL
    ),
    NoteResponse(
        id = 3L,
        title = "Third Note",
        dateCreated = "2024-03-10T09:15:00Z",
        author = "Charlie",
        content = "This is the content of the third note.",
        comments = emptyList(),
        tags = listOf("private", "thoughts"),
        type = com.hellotractor.notes.networok.api.notes.models.NoteTypeResponse.PRIVATE
    ),
    NoteResponse(
        id = 4L,
        title = "Farm Update: North Field",
        dateCreated = "2024-04-12T08:00:00Z",
        author = "Daisy",
        content = "Planted new seeds in the North Field.",
        comments = listOf("Hope it rains soon!"),
        tags = listOf("farming", "update"),
        type = com.hellotractor.notes.networok.api.notes.models.NoteTypeResponse.NORMAL
    ),
    NoteResponse(
        id = 5L,
        title = "Urgent: Fix Tractor",
        dateCreated = "2024-05-20T16:45:00Z",
        author = "Ethan",
        content = "The main tractor broke down and needs immediate repair.",
        comments = emptyList(),
        tags = listOf("repair", "urgent"),
        type = com.hellotractor.notes.networok.api.notes.models.NoteTypeResponse.IMPORTANT
    ),
    NoteResponse(
        id = 6L,
        title = "Harvest Time Expected",
        dateCreated = "2024-06-05T11:20:00Z",
        author = "Fiona",
        content = "Expecting harvest to begin around late August.",
        comments = listOf("Will prep the silos."),
        tags = listOf("harvest", "planning"),
        type = com.hellotractor.notes.networok.api.notes.models.NoteTypeResponse.NORMAL
    )
)
