package com.rabapp.mybudget

import android.util.Log
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

class ExpenseRepository(private val expenseDao: ExpenseDao) {
    fun getExpensesForCategory(categoryId: String): Flow<List<Expense>> {
        return expenseDao.getExpensesForCategory(categoryId)
    }

    suspend fun insertExpense(expense: Expense) {
        expenseDao.insertExpense(expense)
    }

    suspend fun deleteExpense(expense: Expense) {
        expenseDao.deleteExpense(expense)
    }

    suspend fun getExpensesForMonth(yearStr: String, monthStr: String): List<Expense> {
        return expenseDao.getExpensesForMonth(yearStr, monthStr)
    }

    // New method to delete all expenses
    suspend fun deleteAllExpenses() {
        expenseDao.deleteAllExpenses()
    }

    fun getMonthlyTotalFlow(year: String, month: String): Flow<Double> =
        expenseDao.getExpensesForMonthFlow(year, month)
            .map { expenses ->
                expenses.fold(0.0) { acc, expense -> acc + expense.amount }
            }

    suspend fun updateExpense(expense: Expense) {
        expenseDao.updateExpense(expense)
    }
}