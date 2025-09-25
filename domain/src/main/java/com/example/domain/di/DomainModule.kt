package com.example.domain.di

import com.example.data.local.datasource.ExpenseDataSource
import com.example.domain.repository.ExpenseRepository
import com.example.domain.repository.ExpenseRepositoryImpl
import com.example.domain.usecase.AddExpenseUseCase
import com.example.domain.usecase.GetExpensesByCategoryUseCase
import com.example.domain.usecase.GetExpensesByMonthUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
Hilt module that provides dependencies for the domain layer.
It includes use cases and the repository implementation for expenses.
 */
@Module
@InstallIn(SingletonComponent::class)
object DomainModule {

    @Provides
    @Singleton
    fun provideAddExpenseUseCase(
        expenseRepository: ExpenseRepository,
    ): AddExpenseUseCase = AddExpenseUseCase(expenseRepository)

    @Provides
    @Singleton
    fun provideGetExpensesByCategoryUseCase(
        expenseRepository: ExpenseRepository,
    ): GetExpensesByCategoryUseCase = GetExpensesByCategoryUseCase(expenseRepository)

    @Provides
    @Singleton
    fun provideGetExpensesByMonthUseCase(
        expenseRepository: ExpenseRepository,
    ): GetExpensesByMonthUseCase = GetExpensesByMonthUseCase(expenseRepository)

    @Provides
    @Singleton
    fun provideExpenseRepository(
        expenseDataSource : ExpenseDataSource
    ): ExpenseRepository = ExpenseRepositoryImpl(expenseDataSource)

}