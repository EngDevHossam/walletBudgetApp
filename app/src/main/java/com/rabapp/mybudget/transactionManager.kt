package com.rabapp.mybudget

import android.content.Context
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map


class TransactionnManager(private val context: Context) {
    private val database = AppDatabase.getDatabase(context)
    private val transactionDao = database.transactionDao()
    private val categoryDao = database.categoryDao()  // Make sure you have this


    suspend fun addTransaction(transaction: Transaction) {
        val transactionEntity = TransactionEntity(
            id = transaction.id,
            name = transaction.name,
            amount = transaction.amount,
            type = transaction.type,
            // category = transaction.category,
            date = transaction.date
        )
        transactionDao.insertTransaction(transactionEntity)
    }

    suspend fun getIncomeTransactions(): List<Transaction> {
        return transactionDao.getTransactionsByType(TransactionType.INCOME).map { entity ->
            Transaction(
                id = entity.id,
                name = entity.name,
                amount = entity.amount,
                type = entity.type,
                //category = entity.category,
                date = entity.date
            )
        }
    }

    fun getOutcomeCategories(): Flow<List<Category>> {
        return categoryDao.getAllCategories()
            .map { categories ->
                categories.filter { it.isCategory }  // Only get main categories
            }
    }

    suspend fun updateTransaction(transaction: Transaction) {
        val transactionEntity = TransactionEntity(
            id = transaction.id,
            name = transaction.name,
            amount = transaction.amount,
            type = transaction.type,
            date = transaction.date
        )
        transactionDao.updateTransaction(transactionEntity)
    }

    suspend fun deleteTransaction(transaction: Transaction) {
        val transactionEntity = TransactionEntity(
            id = transaction.id,
            name = transaction.name,
            amount = transaction.amount,
            type = transaction.type,
            date = transaction.date
        )
        transactionDao.deleteTransaction(transactionEntity)
    }

    suspend fun getOutcomeTransactions(): List<Transaction> {
        return transactionDao.getTransactionsByType(TransactionType.OUTCOME).map { entity ->
            Transaction(
                id = entity.id,
                name = entity.name,
                amount = entity.amount,
                type = entity.type,
                //category = entity.category,
                date = entity.date
            )
        }
    }

    suspend fun getTransactionsAndCategories(): Pair<List<Transaction>, List<Category>> {
        val incomeTransactions = getIncomeTransactions()
        val outcomeTransactions = getOutcomeTransactions()
        val categories = getOutcomeCategories().first()

        return Pair(incomeTransactions + outcomeTransactions, categories)
    }
    suspend fun getTotalIncome(): Double {
        return transactionDao.getTotalAmountByType(TransactionType.INCOME) ?: 0.0
    }

}