package com.hellotractor.notes.presentation.farmList

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hellotractor.notes.domain.model.NoteOrderType
import com.hellotractor.notes.presentation.farmList.components.EmptyStateContainer
import com.hellotractor.notes.presentation.farmList.components.FarmListItem
import com.hellotractor.notes.presentation.farmList.components.OrderTypeSpinner

@Composable
fun FarmListScreenRoot(
    paddingValues: PaddingValues,
    viewModel: FarmListViewModel
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val event = viewModel::onEvent
    val sideEffect by viewModel.sideEffects.collectAsStateWithLifecycle(initialValue = null)


    FarmListScreen(
        paddingValues = paddingValues,
        uiState = uiState,
        event = event,
        sideEffect = sideEffect
    )

}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun FarmListScreen(
    paddingValues: PaddingValues,
    uiState: FarmListUiState,
    event: (FarmListEvent) -> Unit,
    sideEffect: FarmListSideEffect?
) {

    val context = LocalContext.current


    LaunchedEffect(Unit) {
        if (uiState.notes.isEmpty()){
            event(FarmListEvent.LoadNotes)
        }
    }

    LaunchedEffect(sideEffect) {
        when (sideEffect) {
            is FarmListSideEffect.ShowErrorToast -> {
                Toast.makeText(context, sideEffect.message, Toast.LENGTH_SHORT).show()
            }
            null -> {}
        }

    }

    if (uiState.isLoading) {
        EmptyStateContainer {
            CircularWavyProgressIndicator()
        }
    } else if (uiState.notes.isEmpty()) {
        EmptyStateContainer {
            Text(text = "No notes")
        }
    } else {
        LazyColumn(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp,),
            contentPadding = paddingValues,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                ) {
                    OrderTypeSpinner(uiState.noteOrderType.name) {
                        when(it) {
                            "order_by_date" -> event(FarmListEvent.ChangeOrderType(NoteOrderType.DATE))
                            "order_by_category" -> event(FarmListEvent.ChangeOrderType(NoteOrderType.CATEGORY))
                        }
                    }
                }
            }
            items(count = uiState.notes.size, key = { index -> uiState.notes[index].id }) {
                FarmListItem(note = uiState.notes[it])
            }
        }
    }

}