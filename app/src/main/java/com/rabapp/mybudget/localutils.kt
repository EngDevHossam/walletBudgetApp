package com.rabapp.mybudget

import android.content.Context

object LocaleUtils {
    fun isArabic(context: Context): Boolean {
        return getCurrentLanguage(context) == "ar"
    }

    fun getCurrentLanguage(context: Context): String {
        return context.getSharedPreferences("CurrencyPrefs", Context.MODE_PRIVATE)
            .getString("selected_language", "en") ?: "en"
    }
}

object BudgetLocalizedStrings {
    fun getString(key: String, context: Context): String {
        val language = LocaleUtils.getCurrentLanguage(context)
        return when (language) {
            "ar" -> getArabicString(key)
            else -> getEnglishString(key)
        }
    }

    private fun getEnglishString(key: String): String {
        return when (key) {
            "no_categories_yet" -> "No categories yet"
            "click_to_add_categories" -> "Click + to add categories"
            "add_category" -> "Add Category"
            "add_income" -> "Add Income"
            "edit_income" -> "Edit Income"
            "income_name" -> "Income Name"
            "category_name" -> "Category Name"
            "amount" -> "Amount"
            "description" -> "Description"
            "add" -> "Add"
            "save" -> "Save"
            "cancel" -> "Cancel"
            "delete" -> "Delete"
            "edit" -> "Edit"
            "no_expenses_yet" -> "No expenses yet"
            "no_transaction_yet" -> "No transactions yet"
            "click_to_add_transaction" -> "Click + to add transactions"
            "please_enter_income_name" -> "Please enter income name"
            "please_enter_category_name" -> "Please enter category name"
            "please_enter_amount" -> "Please enter valid amount"
            "please_enter_description" -> "Please enter description"
            "confirm_delete_category_title" -> "Delete Category"
            "confirm_delete_category_message" -> "Are you sure you want to delete '%s'? This action cannot be undone."
            "confirm_delete_transaction_title" -> "Delete Transaction"
            "confirm_delete_transaction_message" -> "Are you sure you want to delete '%s'? This action cannot be undone."
            "add_expense_to_category" -> "Add Expense to %s"
            "enter_expense_description" -> "Enter expense description for %s"
            "groceries" -> "Groceries"
            "rent" -> "Rent"
            "utilities" -> "Utilities"
            "transportation" -> "Transportation"
            "entertainment" -> "Entertainment"
            "healthcare" -> "Healthcare"
            "shopping" -> "Shopping"
            "other" -> "Other"
            "no_enough_money" -> "Not enough money in %s category. Available: %.0f"
            else -> key
        }
    }

    private fun getArabicString(key: String): String {
        return when (key) {
            "no_categories_yet" -> "لا توجد فئات بعد"
            "click_to_add_categories" -> "اضغط + لإضافة فئات"
            "add_category" -> "إضافة فئة"
            "add_income" -> "إضافة دخل"
            "edit_income" -> "تعديل الدخل"
            "income_name" -> "اسم الدخل"
            "category_name" -> "اسم الفئة"
            "amount" -> "المبلغ"
            "description" -> "الوصف"
            "add" -> "إضافة"
            "save" -> "حفظ"
            "cancel" -> "إلغاء"
            "delete" -> "حذف"
            "edit" -> "تعديل"
            "no_expenses_yet" -> "لا توجد مصاريف بعد"
            "no_transaction_yet" -> "لا توجد معاملات بعد"
            "click_to_add_transaction" -> "اضغط + لإضافة معاملات"
            "please_enter_income_name" -> "يرجى إدخال اسم الدخل"
            "please_enter_category_name" -> "يرجى إدخال اسم الفئة"
            "please_enter_amount" -> "يرجى إدخال مبلغ صحيح"
            "please_enter_description" -> "يرجى إدخال الوصف"
            "confirm_delete_category_title" -> "حذف الفئة"
            "confirm_delete_category_message" -> "هل أنت متأكد من حذف '%s'؟ لا يمكن التراجع عن هذا الإجراء."
            "confirm_delete_transaction_title" -> "حذف المعاملة"
            "confirm_delete_transaction_message" -> "هل أنت متأكد من حذف '%s'؟ لا يمكن التراجع عن هذا الإجراء."
            "add_expense_to_category" -> "إضافة مصروف إلى %s"
            "enter_expense_description" -> "أدخل وصف المصروف لـ %s"
            "groceries" -> "البقالة"
            "rent" -> "الإيجار"
            "utilities" -> "المرافق"
            "transportation" -> "المواصلات"
            "entertainment" -> "الترفيه"
            "healthcare" -> "الرعاية الصحية"
            "shopping" -> "التسوق"
            "other" -> "أخرى"
            "no_enough_money" -> "لا يوجد مال كافي في فئة %s. المتاح: %.0f"
            else -> key
        }
    }

    fun isRTL(context: Context): Boolean {
        return LocaleUtils.getCurrentLanguage(context) == "ar"
    }
}
