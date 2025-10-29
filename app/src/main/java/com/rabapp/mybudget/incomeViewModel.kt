package com.rabapp.mybudget

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Calendar

class IncomeViewModel(application: Application) : AndroidViewModel(application) {
    private val transactionManager = TransactionnManager(application)
    private val _incomeTransactions = MutableStateFlow<List<Transaction>>(emptyList())
    val incomeTransactions: StateFlow<List<Transaction>> = _incomeTransactions.asStateFlow()

    private val _totalIncome = MutableStateFlow(0.0)
    val totalIncome: StateFlow<Double> = _totalIncome.asStateFlow()

    init {
        loadIncomeTransactions()
       // calculateTotalIncome()
        loadTotalIncome()

    }

    /*private fun loadIncomeTransactions() {
        viewModelScope.launch {
            _incomeTransactions.value = transactionManager.getIncomeTransactions()
            calculateTotalIncome()
        }
    }*/

    private fun loadIncomeTransactions() {
        viewModelScope.launch {
            val allTransactions = transactionManager.getIncomeTransactions()
            // Filter for current month
            val currentMonthTransactions = allTransactions.filter { transaction ->
                val calendar = Calendar.getInstance().apply {
                    time = transaction.date
                }
                val currentCalendar = Calendar.getInstance()

                calendar.get(Calendar.YEAR) == currentCalendar.get(Calendar.YEAR) &&
                        calendar.get(Calendar.MONTH) == currentCalendar.get(Calendar.MONTH)
            }
            _incomeTransactions.value = currentMonthTransactions
            calculateTotalIncome()
        }
    }

    private fun calculateTotalIncome() {
        _totalIncome.value = _incomeTransactions.value.sumOf { it.amount }
    }

    fun addTransaction(transaction: Transaction) {
        viewModelScope.launch {
            transactionManager.addTransaction(transaction)
            loadIncomeTransactions()
            loadTotalIncome()

        }
    }

    fun updateTransaction(transaction: Transaction) {
        viewModelScope.launch {
            transactionManager.updateTransaction(transaction)
            loadIncomeTransactions()
        }
    }

    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            transactionManager.deleteTransaction(transaction)
            loadIncomeTransactions()
        }
    }

    private fun loadTotalIncome() {
        viewModelScope.launch {
            _totalIncome.value = transactionManager.getTotalIncome()
        }
    }

}