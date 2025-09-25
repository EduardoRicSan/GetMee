package com.example.domain.model

import com.example.data.local.entity.ExpenseEntity

/**

Represents an expense in the domain layer.
 */
data class Expense(
    val id: Int = 0,
    val category: ExpenseCategory,
    val amount: Double,
    val timestamp: Long
)

/**

Enum class defining possible expense categories.
 */
enum class ExpenseCategory {
    ENTERTAINMENT,
    FOOD,
    STREAMING_SERVICES,
    STATIONERY,
    HOME_LOAN,
    PERSONAL_LOAN
}

/**

Extension function to map a database entity to a domain model.
 */
fun ExpenseEntity.toDomain() = Expense(
    id = id,
    category = ExpenseCategory.valueOf(category),
    amount = amount,
    timestamp = timestamp
)

/**

Extension function to map a domain model to a database entity.
 */
fun Expense.toEntity() = ExpenseEntity(
    id = id,
    category = category.name,
    amount = amount,
    timestamp = timestamp
)