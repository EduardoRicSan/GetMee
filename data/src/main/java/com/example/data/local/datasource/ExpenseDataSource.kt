package com.example.data.local.datasource

import com.example.data.local.entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow

/**
Interface for abstracting the data operations related to expenses.
Provides methods for adding, retrieving, and deleting expenses.
 */
interface ExpenseDataSource{
    suspend fun addExpense(expense: ExpenseEntity)
    fun getExpensesByMonth(month: Int, year: Int): Flow<List<ExpenseEntity>>
    fun getExpensesByCategory(category: String): Flow<List<ExpenseEntity>>
    fun getExpenses(): Flow<List<ExpenseEntity>>
    suspend fun deleteExpense(expense: ExpenseEntity)
}