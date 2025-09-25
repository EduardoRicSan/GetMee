package com.example.getmeechallenge.presentation.addexpense

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.model.Expense
import com.example.domain.model.ExpenseCategory
import com.example.domain.usecase.AddExpenseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel responsible for handling the logic of adding a new expense.
 *
 * It interacts with the domain layer through the AddExpenseUseCase.
 * The ViewModel creates an Expense object with the given category,
 * amount, and the current timestamp, and then saves it in a background thread.
 */
@HiltViewModel
class AddExpenseViewModel @Inject constructor(
    private val addExpenseUseCase: AddExpenseUseCase
) : ViewModel() {

    /**
     * Adds a new expense by creating an Expense object
     * and passing it to the AddExpenseUseCase.
     *
     * @param category The selected expense category
     * @param amount The expense amount entered by the user
     */
    fun addExpense(category: ExpenseCategory, amount: Double) {
        viewModelScope.launch(Dispatchers.IO) {
            val expense = Expense(
                category = category,
                amount = amount,
                timestamp = System.currentTimeMillis()
            )
            addExpenseUseCase(expense)
        }
    }
}
