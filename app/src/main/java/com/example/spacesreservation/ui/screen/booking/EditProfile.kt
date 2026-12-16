package com.example.spacesreservation.ui.screen.booking

import androidx.compose.ui.Modifier

fun EditProfile(modifier: Modifier, navegate: ()-> Unit, profileViewModel: ProfileViewModel) {

    // 1. Observamos el estado único del ViewModel
    val uiState by profileViewModel.uiState.collectAsStateWithLifecycle()


}