package com.example.navigationdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigationdemo.ui.theme.NavigationDemoTheme

import com.example.navigationdemo.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController, startDestination = "home", modifier = modifier
    ) {
        composable("home") {
            Home(
                onNavigation = { screen ->
                    when (screen) {
                        is WelcomeScreen -> navController.navigate("welcome/${screen.name}")
                        is ProfileScreen -> navController.navigate("profile")
                        else -> Unit
                    }
                })
        }

        composable("welcome/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""

            Welcome(
                onNavigation = { screen ->
                    when (screen) {
                        is ProfileScreen -> navController.navigate("profile")
                        is HomeScreen -> navController.navigate("home")
                        else -> Unit
                    }
                }, name = name
            )
        }

        composable("profile") {
            Profile(
                onClearBackStack = {
                    navController.navigate("home") {
                        popUpTo("home") {
                            inclusive = true
                        }
                    }
                })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    NavigationDemoTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            MainScreen(modifier = Modifier.padding(innerPadding))
        }
    }
}