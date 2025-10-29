package com.rabapp.mybudget

import androidx.room.Query


class CategoryRepository(private val categoryDao: CategoryDao) {
    val allCategories = categoryDao.getAllCategories()



    suspend fun insertCategory(category: Category) {
        categoryDao.insertCategory(category)
    }

    suspend fun updateCategory(category: Category) {
        categoryDao.updateCategory(category)
    }


    suspend fun deleteCategory(category: Category) {
        categoryDao.deleteCategory(category)
    }

    suspend fun deleteAllCategories() {
        categoryDao.deleteAllCategories()
    }
}