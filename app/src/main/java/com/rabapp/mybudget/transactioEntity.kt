package com.rabapp.mybudget

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey val id: String,
    val name: String,
    val amount: Double,
    val type: TransactionType,
   // val category: String, // Add this field
    val date: Date
)