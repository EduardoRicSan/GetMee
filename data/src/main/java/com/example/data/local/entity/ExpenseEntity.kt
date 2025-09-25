package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
Represents an expense record in the local Room database.
@property id Auto-generated primary key for the expense.
@property category Category of the expense as a String (maps to [ExpenseCategory]).
@property amount The amount spent.
@property timestamp The time when the expense was created, in milliseconds since epoch.
 */
@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String,
    val amount: Double,
    val timestamp: Long
)

