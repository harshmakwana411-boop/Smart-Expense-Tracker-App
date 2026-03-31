package com.example.smartexpensetracker.data.dao

import androidx.room.*
import com.example.smartexpensetracker.data.entity.Expense
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expense ORDER BY date DESC")
    fun getAll(): Flow<List<Expense>>

    @Query("SELECT * FROM expense WHERE id = :id")
    fun getById(id: Long): Flow<Expense>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: Expense)

    @Update
    suspend fun update(expense: Expense)

    @Delete
    suspend fun delete(expense: Expense)

    @Query("SELECT SUM(amount) FROM expense WHERE date >= :start AND date <= :end")
    fun getTotalBetweenDates(start: Long, end: Long): Flow<Double>

    @Query("SELECT category, SUM(amount) as total FROM expense GROUP BY category")
    fun getCategoryTotals(): Flow<List<CategoryTotal>>
}

data class CategoryTotal(val category: String, val total: Double)