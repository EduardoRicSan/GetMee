package com.example.getmeechallenge.presentation.summary

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.model.Expense
import com.example.domain.usecase.GetExpensesByCategoryUseCase
import com.example.domain.usecase.GetExpensesByMonthUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


/**
 * Defines the modes for displaying expenses summary.
 *
 * - BY_CATEGORY: Groups and shows expenses by their category.
 * - BY_MONTH: Groups and shows expenses by the month in which they were recorded.
 */
enum class SummaryMode {
    BY_CATEGORY,
    BY_MONTH
}

/**
 * ViewModel responsible for managing the state and data
 * of the expenses summary screen.
 *
 * Responsibilities:
 * - Keeps track of the current summary mode (by category or by month).
 * - Persists the selected mode using SavedStateHandle so that it survives process death.
 * - Fetches expenses grouped either by category or by month through use cases.
 * - Exposes the summary data as StateFlow to be observed by the UI.
 */
@HiltViewModel
class SummaryViewModel @Inject constructor(
    private val getExpensesByCategoryUseCase: GetExpensesByCategoryUseCase,
    private val getExpensesByMonthUseCase: GetExpensesByMonthUseCase,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _mode = MutableStateFlow(
        savedStateHandle.get<SummaryMode>("summary_mode") ?: SummaryMode.BY_CATEGORY
    )
    val mode: StateFlow<SummaryMode> = _mode.asStateFlow()

    private val _expensesSummary = MutableStateFlow<Map<String, List<Expense>>>(emptyMap())
    val expensesSummary: StateFlow<Map<String, List<Expense>>> = _expensesSummary.asStateFlow()

    init {
        loadData()
    }

    /**
     * Switches the current summary mode and reloads data accordingly.
     * The selected mode is saved in SavedStateHandle for persistence.
     */
    fun switchMode(mode: SummaryMode) {
        _mode.value = mode
        savedStateHandle["summary_mode"] = mode
        loadData()
    }

    /**
     * Loads expenses data depending on the active summary mode:
     * - By category: Uses getExpensesByCategoryUseCase.
     * - By month: Uses getExpensesByMonthUseCase.
     *
     * The results are collected and exposed through expensesSummary.
     */
    private fun loadData() {
        viewModelScope.launch {
            when (_mode.value) {
                SummaryMode.BY_CATEGORY ->
                    getExpensesByCategoryUseCase().collect { _expensesSummary.value = it }

                SummaryMode.BY_MONTH ->
                    getExpensesByMonthUseCase().collect { _expensesSummary.value = it }
            }
        }
    }
}

