package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow

/**
DAO interface for accessing and manipulating expenses in the Room database.
 */
@Dao
interface ExpenseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: ExpenseEntity)

    @Query("SELECT * FROM expenses")
    fun getAllExpenses(): Flow<List<ExpenseEntity>>

    @Query("SELECT * FROM expenses WHERE strftime('%m', timestamp/1000, 'unixepoch') = :month AND strftime('%Y', timestamp/1000, 'unixepoch') = :year")
    fun getExpensesByMonth(month: String, year: String): Flow<List<ExpenseEntity>>

    @Query("SELECT * FROM expenses WHERE category = :category")
    fun getExpensesByCategory(category: String): Flow<List<ExpenseEntity>>

    @Delete
    suspend fun delete(expense: ExpenseEntity)
}