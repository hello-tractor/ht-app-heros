package com.hellotractor.android.notes

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.commit
import com.hellotractor.notes.presentation.farms.FarmsScreen
import com.hellotractor.notes.presentation.farms.FarmsViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: FarmsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Host the Compose FarmsScreen directly from the Activity
        setContent {
            val state by viewModel.state.collectAsState()
            FarmsScreen(state = state) { event ->
                viewModel.onEvent(event)
            }
        }





    }
}