package com.example.data.local.datasource

import com.example.data.local.dao.ExpenseDao
import com.example.data.local.entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


/**
Implementation of [ExpenseDataSource] that uses [ExpenseDao] to perform data operations.
Handles CRUD operations for expenses using Room database.
 */
class ExpenseDataSourceImpl @Inject constructor(
    private val dao: ExpenseDao,
) : ExpenseDataSource {


    override suspend fun addExpense(expense: ExpenseEntity) {
        dao.insert(
            ExpenseEntity(
                id = expense.id,
                category = expense.category,
                amount = expense.amount,
                timestamp = expense.timestamp
            )
        )
    }

    override fun getExpensesByMonth(month: Int, year: Int): Flow<List<ExpenseEntity>> {
        return dao.getExpensesByMonth(
            month.toString().padStart(2, '0'),
            year.toString()
        ).map { list ->
            list.map {
                ExpenseEntity(it.id, it.category, it.amount, it.timestamp)
            }
        }
    }

    override fun getExpensesByCategory(category: String): Flow<List<ExpenseEntity>> {
        return dao.getExpensesByCategory(category).map { list ->
            list.map {
                ExpenseEntity(it.id, it.category, it.amount, it.timestamp)
            }
        }
    }

    override fun getExpenses(): Flow<List<ExpenseEntity>> {
        return dao.getAllExpenses()
    }

    override suspend fun deleteExpense(expense: ExpenseEntity) = dao.delete(expense)

}