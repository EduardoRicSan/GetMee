package com.example.getmeechallenge.presentation.summary

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.domain.model.Expense
import com.example.domain.model.ExpenseCategory
import com.example.getmeechallenge.R
import com.example.getmeechallenge.ui.common.LottieFromAssets
import com.example.getmeechallenge.ui.common.getIcon
import kotlinx.coroutines.delay


/**
 * Composable screen that displays the summary of expenses.
 *
 * - Shows a TabRow to switch between "By Category" and "By Month" modes.
 * - Displays either a placeholder animation when no data is available or
 *   cards with expense summaries for each category/month.
 * - Includes a FloatingActionButton to navigate to the AddExpense screen.
 * - Also renders a BarChart to visualize the expenses.
 *
 * @param viewModel Provides the data and logic for managing expenses summary.
 * @param onAddExpenseClick Callback triggered when the user clicks the FAB to add a new expense.
 */
@Composable
fun SummaryScreen(
    viewModel: SummaryViewModel,
    onAddExpenseClick: () -> Unit
) {
    val mode by viewModel.mode.collectAsState()
    val summary by viewModel.expensesSummary.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddExpenseClick) {
                Icon(Icons.Default.Add, contentDescription = "Agregar gasto")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {

            // Tabs for switching between modes
            TabRow(selectedTabIndex = mode.ordinal) {
                Tab(
                    selected = mode == SummaryMode.BY_CATEGORY,
                    onClick = { viewModel.switchMode(SummaryMode.BY_CATEGORY) },
                    text = { Text("By Category") }
                )
                Tab(
                    selected = mode == SummaryMode.BY_MONTH,
                    onClick = { viewModel.switchMode(SummaryMode.BY_MONTH) },
                    text = { Text("By Month") }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "My Expenses",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp)
            )

            if (summary.isEmpty()) {
                LottieFromAssets(asset = R.raw.no_data_found, size = 400.dp)
            } else {
                val scrollState = rememberScrollState()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(scrollState)
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    summary.forEach { (key, expenses) ->
                        val total = expenses.sumOf { it.amount }
                        val isCategoryMode = mode == SummaryMode.BY_CATEGORY
                        val category = if (isCategoryMode && ExpenseCategory.values().any { it.name == key }) {
                            ExpenseCategory.valueOf(key)
                        } else null

                        Card(
                            modifier = Modifier
                                .width(160.dp)
                                .height(120.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Box(modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)) {
                                Column(
                                    modifier = Modifier.align(Alignment.TopStart)
                                ) {
                                    Text(
                                        text = if (isCategoryMode && category != null)
                                            category.name.replace("_", " ").capitalize()
                                        else key,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "$$total",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }

                                if (isCategoryMode && category != null) {
                                    Icon(
                                        imageVector = category.getIcon(),
                                        contentDescription = category.name,
                                        modifier = Modifier
                                            .size(32.dp)
                                            .align(Alignment.BottomEnd)
                                            .alpha(0.3f),
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Bar chart visualization of expenses
                BarChart(expenseSummary = summary)
            }
        }
    }
}

/**
 * Composable that renders a bar chart for the given expenses summary.
 *
 * - Each entry in the summary is represented as a vertical bar.
 * - Displays a tooltip with the total amount when a bar is tapped.
 * - The tooltip automatically disappears after a short delay.
 * - Allows horizontal scrolling if bars exceed the screen width.
 *
 * @param expenseSummary A map where keys are labels (categories/months)
 *                       and values are lists of expenses for each label.
 */
@Composable
fun BarChart(expenseSummary: Map<String, List<Expense>>) {
    val data = expenseSummary.map { (label, expenses) ->
        label to expenses.sumOf { it.amount }
    }
    if (data.isEmpty()) return

    val maxValue = (data.maxOf { it.second }).takeIf { it > 0 } ?: 1.0
    val scrollState = rememberScrollState()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .horizontalScroll(scrollState)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        data.forEach { (label, total) ->
            var showTooltip by remember { mutableStateOf(false) }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier
                    .height(220.dp)
                    .pointerInput(Unit) {
                        detectTapGestures { showTooltip = true }
                    }
            ) {
                // Tooltip showing total expense when bar is tapped
                AnimatedVisibility(visible = showTooltip) {
                    Surface(
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                        shape = RoundedCornerShape(4.dp),
                        tonalElevation = 4.dp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    ) {
                        Text(
                            text = "$$total",
                            color = MaterialTheme.colorScheme.surface,
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                // Bar representing the total amount for the label
                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .height((total / maxValue * 180).dp)
                        .background(MaterialTheme.colorScheme.primary)
                )

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1
                )
            }

            // Automatically hide tooltip after 2 seconds
            if (showTooltip) {
                LaunchedEffect(key1 = showTooltip) {
                    delay(2000)
                    showTooltip = false
                }
            }
        }
    }
}




