package com.example.spacesreservation.ui.screen.spaces

import android.widget.Button
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

class SpacesListScreen {
    @Composable
    fun SpacesListScreen(
        onNavigateToBookings: () -> Unit
    ) {
        Column {
            Text("SpaceBooking")
            Button(onClick = onNavigateToBookings) {
                Text("Les meves reserves")
            }
        }
    }
}