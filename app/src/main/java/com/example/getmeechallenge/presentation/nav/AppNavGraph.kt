package com.example.getmeechallenge.presentation.nav

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.getmeechallenge.presentation.addexpense.AddExpenseScreen
import com.example.getmeechallenge.presentation.summary.SummaryScreen
import com.example.getmeechallenge.presentation.summary.SummaryViewModel


/**
 * Represents the different screens (routes) in the application.
 *
 * Each object inside the sealed class corresponds to a destination
 * in the navigation graph with its associated route string.
 */
sealed class Screen(val route: String) {
    object Summary : Screen("summary")
    object AddExpense : Screen("add_expense")
}

/**
 * Defines the navigation graph of the application using Jetpack Compose Navigation.
 *
 * - The start destination is the Summary screen.
 * - Navigates between the Summary and AddExpense screens.
 *
 * @param navController The NavHostController used to manage app navigation.
 */
@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Summary.route
    ) {
        composable(Screen.Summary.route) { backStackEntry ->
            val viewModel: SummaryViewModel = hiltViewModel(backStackEntry)

            SummaryScreen(
                viewModel = viewModel,
                onAddExpenseClick = { navController.navigate(Screen.AddExpense.route) }
            )
        }
        composable(Screen.AddExpense.route) {
            AddExpenseScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
