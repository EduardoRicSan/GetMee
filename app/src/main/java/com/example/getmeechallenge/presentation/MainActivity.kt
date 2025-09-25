package com.example.getmeechallenge.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.getmeechallenge.presentation.nav.AppNavGraph
import com.example.getmeechallenge.ui.theme.GetMeeChallengeTheme
import dagger.hilt.android.AndroidEntryPoint

/**
MainActivity is the entry point of the app.
It sets up the Jetpack Compose content and initializes the navigation graph.
Edge-to-edge display is enabled for immersive UI.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GetMeeChallengeTheme {
                val navController = rememberNavController()
                    AppNavGraph(navController = navController)
            }
        }
    }
}