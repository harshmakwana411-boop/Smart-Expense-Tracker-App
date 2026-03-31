package com.example.smartexpensetracker.viewmodel

import androidx.lifecycle.*
import com.example.smartexpensetracker.data.dao.CategoryTotal
import com.example.smartexpensetracker.data.entity.Expense
import com.example.smartexpensetracker.repository.ExpenseRepository
import kotlinx.coroutines.launch

class ExpenseViewModel(private val repository: ExpenseRepository) : ViewModel() {
    val allExpenses: LiveData<List<Expense>> = repository.allExpenses.asLiveData()

    fun insert(expense: Expense) = viewModelScope.launch {
        repository.insert(expense)
    }

    fun update(expense: Expense) = viewModelScope.launch {
        repository.update(expense)
    }

    fun delete(expense: Expense) = viewModelScope.launch {
        repository.delete(expense)
    }

    fun getTotalBetweenDates(start: Long, end: Long): LiveData<Double> {
        return repository.getTotalBetweenDates(start, end).asLiveData()
    }

    fun getCategoryTotals(): LiveData<List<CategoryTotal>> {
        return repository.getCategoryTotals().asLiveData()
    }
}

class ExpenseViewModelFactory(private val repository: ExpenseRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ExpenseViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ExpenseViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}