package com.example.spacesreservation.ui.screen.spaces

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.spacesreservation.data.Space
import com.example.spacesreservation.ui.screen.space.SpacesUiState

@Composable
fun SpacesListScreen(
    uiState: SpacesUiState,
    onSearchChange: (String) -> Unit,
    onSpaceClick: (Space) -> Unit,
    onMyBookingsClick: () -> Unit
) {
    Column {
        Text("SpaceBooking")

        Button(onClick = onMyBookingsClick) {
            Text("Les meves reserves")
        }

        OutlinedTextField(
            value = uiState.searchQuery,      // lo que se ve escrito
            onValueChange = onSearchChange,   // avisa al teclear
            label = { Text("Cercar") }
        )

        LazyColumn {
            items(uiState.spaces) { space ->  // una tarjeta por espacio
                Card(onClick = { onSpaceClick(space) }) {
                    Text(space.name)
                    Text("${space.category} · ${space.capacity} persones · ${space.pricePerHour} €/h")
                }
            }
        }
    }
}