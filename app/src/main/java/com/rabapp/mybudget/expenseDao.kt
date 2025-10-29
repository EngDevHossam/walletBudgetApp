package com.rabapp.mybudget

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses WHERE categoryId = :categoryId ORDER BY date DESC")
    fun getExpensesForCategory(categoryId: String): Flow<List<Expense>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: Expense)

    @Delete
    suspend fun deleteExpense(expense: Expense)

  /*  @Query("SELECT * FROM expenses WHERE strftime('%Y', date/1000, 'unixepoch') = :yearStr AND strftime('%m', date/1000, 'unixepoch') = :monthStr")
    fun getExpensesForMonth(yearStr: String, monthStr: String): List<Expense>

*/
    @Query("DELETE FROM expenses")
    suspend fun deleteAllExpenses()

    @Query("SELECT * FROM expenses WHERE strftime('%Y', date / 1000, 'unixepoch') = :year AND strftime('%m', date / 1000, 'unixepoch') = :month")
    suspend fun getExpensesForMonth(year: String, month: String): List<Expense>  // Changed to suspend function returning List

    @Query("SELECT * FROM expenses WHERE strftime('%Y', date / 1000, 'unixepoch') = :year AND strftime('%m', date / 1000, 'unixepoch') = :month")
    fun getExpensesForMonthFlow(year: String, month: String): Flow<List<Expense>>  // Separate function for Flow
    @Update
    suspend fun updateExpense(expense: Expense)
   /* @Query("SELECT * FROM expenses WHERE strftime('%Y', date / 1000, 'unixepoch') = :year AND strftime('%m', date / 1000, 'unixepoch') = :month")
    fun getExpensesForMonth(year: String, month: String): Flow<List<Expense>>*/
    /*   @Query("SELECT * FROM expenses WHERE strftime('%Y', date) = :yearStr AND strftime('%m', date) = :monthStr")
        fun getExpensesForMonth(yearStr: String, monthStr: String): List<Expense>*/
}

