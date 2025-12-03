package com.hellotractor.notes.presentation.farms

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.unit.dp
import com.hellotractor.notes.domain.model.Note
import java.text.DateFormat
import java.util.*

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun FarmsScreen(
    state: FarmsState,
    onEvent: (FarmsEvent) -> Unit
) {

    val pullRefreshState = rememberPullRefreshState(
        refreshing = state.isLoading,
        onRefresh = { onEvent(FarmsEvent.Refresh) }
    )
    Scaffold{ paddingValues ->
        Surface(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 8.dp)
                .padding(top = 56.dp)
//                .safeContentPadding()
                .fillMaxSize(),
            color = MaterialTheme.colors.background
        ) {
            Column(modifier = Modifier
                .fillMaxSize()) {
                var expanded by remember { mutableStateOf(false) }
                val selectedText = when (state.selectedOrder) {
                    Order.DATE -> "Date"
                    Order.CATEGORY -> "Category"
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Sort by: $selectedText",
                            modifier = Modifier
                                .clickable { expanded = true }
                                .padding(8.dp)
                        )
                        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                            DropdownMenuItem(onClick = {
                                expanded = false
                                onEvent(FarmsEvent.ChangeOrder(Order.DATE))
                            }) { Text("order_by_date") }
                            DropdownMenuItem(onClick = {
                                expanded = false
                                onEvent(FarmsEvent.ChangeOrder(Order.CATEGORY))
                            }) { Text("order_by_category") }
                        }

                    }

                }



                Box(modifier = Modifier.fillMaxSize() .pullRefresh(pullRefreshState)) {
                    if (state.isLoading && state.notes.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }

                } else if (state.notes.isEmpty()) {
                    Text(state.errorMessage ?: "No farms found", modifier = Modifier.padding(8.dp))
                } else {
                    LazyColumn {
                        items(state.notes) { note: Note ->
                            FarmItem(note)
                        }
                    }
                }
                    PullRefreshIndicator(
                        refreshing = state.isLoading && state.notes.isNotEmpty(),
                        state = pullRefreshState,
                        modifier = Modifier.align(Alignment.TopCenter)
                    )
                }

            }
        }
    }
}

@Composable
fun FarmItem(note: Note) {
    Surface(
        modifier = Modifier.padding(vertical = 4.dp), // Adds space between each farm item
        shape = RoundedCornerShape(8.dp), // 2. Add corner radius
        border = BorderStroke(1.dp, Color(0xFFFFA500)), // 3. Add a 1dp light orange border
        elevation = 2.dp,
                color = MaterialTheme.colors.background) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Text(text = note.title, style = MaterialTheme.typography.h6)
            Text(text = note.category, style = MaterialTheme.typography.body2)
            Text(
                text = DateFormat.getDateTimeInstance().format(Date(note.dateCreated)),
                style = MaterialTheme.typography.caption
            )
        }
    }
}
