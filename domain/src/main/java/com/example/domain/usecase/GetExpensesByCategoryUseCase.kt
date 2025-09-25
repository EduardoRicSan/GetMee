package com.example.domain.usecase

import com.example.domain.model.Expense
import com.example.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
Use case responsible for fetching expenses grouped by category.
Retrieves all expenses from the [ExpenseRepository] and groups them into a map where the key is
the category name and the value is the list of expenses belonging to that category.
*/
class GetExpensesByCategoryUseCase @Inject constructor(
    private val repository: ExpenseRepository
) {
    operator fun invoke(): Flow<Map<String, List<Expense>>> {
        return repository.getExpenses().map { expenses ->
            expenses.groupBy { it.category.name }
        }
    }
}