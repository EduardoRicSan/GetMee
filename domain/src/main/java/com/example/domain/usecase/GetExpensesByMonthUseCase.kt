package com.example.domain.usecase

import com.example.domain.model.Expense
import com.example.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

/**
Use case responsible for fetching expenses grouped by month.
Retrieves all expenses from the [ExpenseRepository] and groups them into a map where the key is
the month in "yyyy-MM" format and the value is the list of expenses for that month.
 */
class GetExpensesByMonthUseCase @Inject constructor(
    private val repository: ExpenseRepository
) {
    private val formatter = SimpleDateFormat("yyyy-MM", Locale.getDefault())

    operator fun invoke(): Flow<Map<String, List<Expense>>> {
        return repository.getExpenses().map { expenses ->
            expenses.groupBy { expense ->
                formatter.format(Date(expense.timestamp))
            }
        }
    }
}