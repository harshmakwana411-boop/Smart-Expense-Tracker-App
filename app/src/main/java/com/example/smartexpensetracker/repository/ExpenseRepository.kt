package com.example.smartexpensetracker.repository

import com.example.smartexpensetracker.data.dao.CategoryTotal
import com.example.smartexpensetracker.data.dao.ExpenseDao
import com.example.smartexpensetracker.data.entity.Expense
import kotlinx.coroutines.flow.Flow

class ExpenseRepository(private val expenseDao: ExpenseDao) {
    val allExpenses: Flow<List<Expense>> = expenseDao.getAll()

    suspend fun insert(expense: Expense) {
        expenseDao.insert(expense)
    }

    suspend fun update(expense: Expense) {
        expenseDao.update(expense)
    }

    suspend fun delete(expense: Expense) {
        expenseDao.delete(expense)
    }

    fun getTotalBetweenDates(start: Long, end: Long): Flow<Double> {
        return expenseDao.getTotalBetweenDates(start, end)
    }

    fun getCategoryTotals(): Flow<List<CategoryTotal>> {
        return expenseDao.getCategoryTotals()
    }
}