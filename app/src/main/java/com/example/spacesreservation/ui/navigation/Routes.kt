package com.example.spacesreservation.ui.navigation

sealed class Routes(val route: String) {
    data object ShowSpaces : Routes("show_spaces")
}