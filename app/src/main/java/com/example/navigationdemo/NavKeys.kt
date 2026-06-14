package com.example.navigationdemo

sealed interface Screen

data object HomeScreen : Screen

data class WelcomeScreen(
    val name: String
) : Screen

data object ProfileScreen : Screen