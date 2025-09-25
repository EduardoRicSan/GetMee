package com.example.domain.repository

import com.example.domain.model.Expense
import kotlinx.coroutines.flow.Flow

/**
Repository interface for managing expenses in the domain layer.
Provides methods to add, retrieve, and delete expenses.
*/
interface ExpenseRepository {
    suspend fun addExpense(expense: Expense)
    fun getExpensesByMonth(month: Int, year: Int): Flow<List<Expense>>
    fun getExpensesByCategory(category: String): Flow<List<Expense>>
    fun getExpenses(): Flow<List<Expense>>
    suspend fun deleteExpense(expense: Expense)
}