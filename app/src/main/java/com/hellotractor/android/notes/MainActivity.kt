package com.hellotractor.android.notes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import com.hellotractor.notes.presentation.AppContainer
import com.hellotractor.notes.data.DataModule

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initialize manual DI
        AppContainer.notesRepository = DataModule.provideNotesRepository()

        // Use the XML activity layout which contains a fragment container
        setContentView(R.layout.activity_main)

        // Load the FarmsFragment into the container if not already present
        if (supportFragmentManager.findFragmentById(R.id.fragment_container) == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, com.hellotractor.notes.presentation.farms.FarmsFragment())
                .commit()
        }
    }
}