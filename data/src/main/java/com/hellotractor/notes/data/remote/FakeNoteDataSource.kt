package com.hellotractor.notes.data.remote

import com.hellotractor.notes.domain.model.Note

class FakeNoteDataSource {

    fun getNotes(): List<Note> {
        return listOf(
            Note("note_1", "Note Title 1", "This is the content of note 1.", System.currentTimeMillis(), "Work"),
            Note("note_2", "Note Title 2", "This is the content of note 2.", System.currentTimeMillis() - 2 * 60_000L, "Personal"),
            Note("note_3", "Note Title 3", "This is the content of note 3.", System.currentTimeMillis() - 4 * 60_000L, "Ideas"),
            Note("note_4", "Note Title 4", "This is the content of note 4.", System.currentTimeMillis() - 6 * 60_000L, "Shopping"),
            Note("note_5", "Note Title 5", "This is the content of note 5.", System.currentTimeMillis() - 8 * 60_000L, "Work"),
            Note("note_6", "Note Title 6", "This is the content of note 6.", System.currentTimeMillis() - 10 * 60_000L, "Personal"),
            Note("note_7", "Note Title 7", "This is the content of note 7.", System.currentTimeMillis() - 12 * 60_000L, "Ideas"),
            Note("note_8", "Note Title 8", "This is the content of note 8.", System.currentTimeMillis() - 14 * 60_000L, "Shopping"),
            Note("note_9", "Note Title 9", "This is the content of note 9.", System.currentTimeMillis() - 16 * 60_000L, "Work"),
            Note("note_10", "Note Title 10", "This is the content of note 10.", System.currentTimeMillis() - 18 * 60_000L, "Personal"),
            Note("note_11", "Note Title 11", "This is the content of note 11.", System.currentTimeMillis() - 20 * 60_000L, "Ideas"),
            Note("note_12", "Note Title 12", "This is the content of note 12.", System.currentTimeMillis() - 22 * 60_000L, "Shopping"),
            Note("note_13", "Note Title 13", "This is the content of note 13.", System.currentTimeMillis() - 24 * 60_000L, "Work"),
            Note("note_14", "Note Title 14", "This is the content of note 14.", System.currentTimeMillis() - 26 * 60_000L, "Personal"),
            Note("note_15", "Note Title 15", "This is the content of note 15.", System.currentTimeMillis() - 28 * 60_000L, "Ideas"),
            Note("note_16", "Note Title 16", "This is the content of note 16.", System.currentTimeMillis() - 30 * 60_000L, "Shopping"),
            Note("note_17", "Note Title 17", "This is the content of note 17.", System.currentTimeMillis() - 32 * 60_000L, "Work"),
            Note("note_18", "Note Title 18", "This is the content of note 18.", System.currentTimeMillis() - 34 * 60_000L, "Personal"),
            Note("note_19", "Note Title 19", "This is the content of note 19.", System.currentTimeMillis() - 36 * 60_000L, "Ideas"),
            Note("note_20", "Note Title 20", "This is the content of note 20.", System.currentTimeMillis() - 38 * 60_000L, "Shopping")
        )
    }

}