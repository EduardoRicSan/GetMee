package com.example.domain.repository

import com.example.data.local.datasource.ExpenseDataSource
import com.example.domain.model.Expense
import com.example.domain.model.ExpenseCategory
import com.example.domain.model.toDomain
import com.example.domain.model.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
Concrete implementation of [ExpenseRepository] that connects the domain layer
to the data layer through [ExpenseDataSource].
Handles the conversion between domain models and database entities.
 */
class ExpenseRepositoryImpl @Inject constructor(
    private val expenseDataSource: ExpenseDataSource
) : ExpenseRepository {

    override suspend fun addExpense(expense: Expense) {
        expenseDataSource.addExpense(expense.toEntity())
    }

    override fun getExpensesByMonth(month: Int, year: Int): Flow<List<Expense>> {
        return expenseDataSource.getExpensesByMonth(month, year).map { list ->
            list.map {
                Expense(it.id, ExpenseCategory.valueOf(it.category), it.amount, it.timestamp)
            }
        }
    }

    override fun getExpensesByCategory(category: String): Flow<List<Expense>> {
        return expenseDataSource.getExpensesByCategory(category)
            .map { list ->
                list.map {
                    Expense(it.id, ExpenseCategory.valueOf(it.category), it.amount, it.timestamp)
                }
            }
    }

    override fun getExpenses(): Flow<List<Expense>> {
        return expenseDataSource.getExpenses().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun deleteExpense(expense: Expense) = expenseDataSource.deleteExpense(expense.toEntity())

}