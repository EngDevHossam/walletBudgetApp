package com.rabapp.mybudget

import androidx.compose.runtime.mutableStateListOf
import java.util.Date
import java.util.UUID

// Enum for transaction type
enum class TransactionType {
    INCOME, OUTCOME
}

// Data class for Transaction
data class Transaction(
    val id: String,
    var name: String,
    var amount: Double,
    val type: TransactionType,

    val date: Date = Date()
)



object TransactionManager {
    private val _transactions = mutableStateListOf<Transaction>()
    val transactions: List<Transaction>
        get() = _transactions

    fun addTransaction(transaction: Transaction) {
        _transactions.add(transaction)
    }

    fun updateTransaction(transaction: Transaction) {
        val index = _transactions.indexOfFirst { it.id == transaction.id }
        if (index != -1) {
            _transactions[index] = transaction
        }
    }

    fun deleteTransaction(transaction: Transaction) {
        _transactions.remove(transaction)
    }

    fun getAllTransactions(): List<Transaction> {
        return _transactions.toList()
    }

    fun getIncomeTransactions(): List<Transaction> {
        return _transactions.filter { it.type == TransactionType.INCOME }
    }

    fun getOutcomeTransactions(): List<Transaction> {
        return _transactions.filter { it.type == TransactionType.OUTCOME }
    }
}

