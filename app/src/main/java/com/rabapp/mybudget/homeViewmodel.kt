package com.rabapp.mybudget

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val transactionManager = TransactionnManager(application)
    private val _totalIncome = MutableStateFlow(0.0)
    val totalIncome: StateFlow<Double> = _totalIncome.asStateFlow()

    private val _totalOutcome = MutableStateFlow(0.0)
    val totalOutcome: StateFlow<Double> = _totalOutcome.asStateFlow()

    init {
        loadTotals()
    }

    fun loadTotals() {
        viewModelScope.launch {
            // Get income transactions
            val incomeTransactions = transactionManager.getIncomeTransactions()
            _totalIncome.value = incomeTransactions.sumOf { it.amount }

            // Collect outcome categories Flow
            transactionManager.getOutcomeCategories()
                .collect { categories ->
                    _totalOutcome.value = categories.sumOf { it.amount }
                }
        }
    }

}