package com.rabapp.mybudget

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date
import java.util.UUID

@Entity(tableName = "categories")
data class Category(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val name: String,              // For category name like "Food"
    val description: String = "",   // For expense description like "Tomato"
    val amount: Double,
    val type: TransactionType,
    val date: Date = Date(),
    val isCategory: Boolean = false,
    val categoryId: String? = null  // To link expenses to their parent category
)