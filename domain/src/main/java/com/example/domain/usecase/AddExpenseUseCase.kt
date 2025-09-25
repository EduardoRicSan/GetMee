package com.example.domain.usecase

import com.example.domain.model.Expense
import com.example.domain.repository.ExpenseRepository
import javax.inject.Inject

/**
Use case responsible for adding a new [Expense] to the repository.
Encapsulates the domain logic for creating expenses and delegates persistence to [ExpenseRepository].
*/
class AddExpenseUseCase @Inject constructor(
    private val repository: ExpenseRepository
) {
    suspend operator fun invoke(expense: Expense) {
        repository.addExpense(expense)
    }
}