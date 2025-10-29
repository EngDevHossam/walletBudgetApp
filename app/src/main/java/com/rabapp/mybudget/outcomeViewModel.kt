package com.rabapp.mybudget

import android.app.Application
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.forEach
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.YearMonth
import java.util.Calendar
import java.util.Currency
import java.util.Locale


/*
class OutcomeViewModel(application: Application) : AndroidViewModel(application) {
    private val database: AppDatabase = AppDatabase.getDatabase(application)
    private val categoryRepository: CategoryRepository
    private val expenseRepository: ExpenseRepository
    private val PREFS_NAME = "ExpensesPrefs"
    private val MONTHLY_TOTAL_KEY = "monthly_total"
    private val sharedPreferenceoutcome = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // Current period tracking
    private val _currentYear = MutableStateFlow(Calendar.getInstance().get(Calendar.YEAR))
    private val _currentMonth = MutableStateFlow(Calendar.getInstance().get(Calendar.MONTH))
    val currentYear: StateFlow<Int> = _currentYear.asStateFlow()
    val currentMonth: StateFlow<Int> = _currentMonth.asStateFlow()
    private val sharedPreferences = application.getSharedPreferences("MonthTracker", Context.MODE_PRIVATE)
    private val currencyPreferences = application.getSharedPreferences("CurrencyPrefs", Context.MODE_PRIVATE)
    private var lastKnownCurrency = currencyPreferences.getString("LAST_CURRENCY", null)

    // Expenses state
    private val _expenses = MutableStateFlow<Map<String, List<Expense>>>(emptyMap())
    val expenses: StateFlow<Map<String, List<Expense>>> = _expenses.asStateFlow()

    // Initialize repositories first
    init {
        categoryRepository = CategoryRepository(database.categoryDao())
        expenseRepository = ExpenseRepository(database.expenseDao())
        viewModelScope.launch {
            initializeData()
        }
    }

    // Categories state
    val categories: StateFlow<List<Category>> = categoryRepository.allCategories
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    // Monthly total expenses with persistence
    val monthlyTotalExpenses: StateFlow<Double> = combine(
        expenseRepository.getMonthlyTotalFlow(
            _currentYear.value.toString(),
            String.format("%02d", _currentMonth.value + 1)
        ),
        _currentYear,
        _currentMonth
    ) { total, year, month ->
        // Persist the total in SharedPreferences
        val key = "MONTHLY_TOTAL_${year}_${String.format("%02d", month + 1)}"
        sharedPreferenceoutcome.edit()
            .putFloat(key, total.toFloat())
            .apply()
        total
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        // Retrieve the last known total for the current month, defaulting to 0 if not found
        run {
            val currentKey = "MONTHLY_TOTAL_${_currentYear.value}_${String.format("%02d", _currentMonth.value + 1)}"
            sharedPreferenceoutcome.getFloat(currentKey, 0f).toDouble()
        }
    )

    // Secondary initialization
    init {
        viewModelScope.launch {
            loadMonthlyExpenses()
            observeCurrencyChanges(getApplication())
            initializeData()
        }
    }

    private suspend fun initializeData() {
        try {
            loadMonthlyExpenses()

            // Collect categories and wait for them to be available
            categories.collect { categoryList ->
                if (categoryList.isNotEmpty()) {
                    categoryList.forEach { category ->
                        loadExpensesForCategory(category.id)
                    }
                    return@collect // Exit after first successful load
                }
            }
        } catch (e: Exception) {
            Log.e("OutcomeViewModel", "Error initializing data", e)
        }
    }

    private fun observeCurrencyChanges(application: Application) {
        viewModelScope.launch {
            while (true) {
                val currentCurrency = CurrencyManager.getStoredCurrency(application)
                if (lastKnownCurrency != currentCurrency) {
                    lastKnownCurrency = currentCurrency
                    currencyPreferences.edit().putString("LAST_CURRENCY", currentCurrency).apply()
                    loadMonthlyExpenses()
                }
                delay(500)
            }
        }
    }

    fun loadMonthlyExpenses() {
        viewModelScope.launch {
            try {
                val yearStr = _currentYear.value.toString()
                val monthStr = String.format("%02d", _currentMonth.value + 1)
                val key = "MONTHLY_TOTAL_${yearStr}_${monthStr}"

                val expenses = withContext(Dispatchers.IO) {
                    expenseRepository.getExpensesForMonth(yearStr, monthStr)
                }

                val total = expenses.fold(0.0) { acc, expense -> acc + expense.amount }
                sharedPreferenceoutcome.edit()
                    .putFloat(key, total.toFloat())
                    .apply()

                Log.d("OutcomeViewModel", "Monthly total loaded: $total for $yearStr-$monthStr")
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading monthly total", e)
            }
        }
    }

    fun checkAndResetCategoriesForNewMonth() {
        val currentCalendar = Calendar.getInstance()
        val currentYear = currentCalendar.get(Calendar.YEAR)
        val currentMonth = currentCalendar.get(Calendar.MONTH)

        val storedYear = sharedPreferences.getInt("LAST_TRACKED_YEAR", -1)
        val storedMonth = sharedPreferences.getInt("LAST_TRACKED_MONTH", -1)

        if (storedYear == -1 || storedMonth == -1 ||
            storedYear != currentYear || storedMonth != currentMonth) {

            viewModelScope.launch {
                // Delete only categories, keeping expenses intact
                categoryRepository.deleteAllCategories()

                // Update the tracking information
                sharedPreferences.edit()
                    .putInt("LAST_TRACKED_YEAR", currentYear)
                    .putInt("LAST_TRACKED_MONTH", currentMonth)
                    .apply()

                _currentYear.value = currentYear
                _currentMonth.value = currentMonth

                loadMonthlyExpenses()
            }
        }
    }

    fun addExpense(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                expenseRepository.insertExpense(expense)
                expense.categoryId?.let { loadExpensesForCategory(it) }
                loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error adding expense", e)
            }
        }
    }


    fun loadExpensesForCategory(categoryId: String) {
        viewModelScope.launch {
            try {
                expenseRepository.getExpensesForCategory(categoryId)
                    .collect { allExpenses ->
                        // Filter expenses for selected month and year
                        val selectedMonthExpenses = allExpenses.filter { expense ->
                            val calendar = Calendar.getInstance().apply {
                                time = expense.date
                            }
                            val expenseYear = calendar.get(Calendar.YEAR)
                            val expenseMonth = calendar.get(Calendar.MONTH)

                            expenseYear == _currentYear.value && expenseMonth == _currentMonth.value
                        }
                        _expenses.update { currentExpenses ->
                            currentExpenses + (categoryId to selectedMonthExpenses)
                        }
                    }
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading expenses for category $categoryId", e)
            }
        }
    }


    fun loadAllExpenses() {
        viewModelScope.launch {
            try {
                categories.value.forEach { category ->
                    loadExpensesForCategory(category.id)
                }
                loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading all expenses", e)
            }
        }
    }

    fun addCategory(category: Category) {
        viewModelScope.launch(Dispatchers.IO) {
            categoryRepository.insertCategory(category)
        }
    }

    fun updateCategory(category: Category) {
        viewModelScope.launch(Dispatchers.IO) {
            categoryRepository.updateCategory(category)
        }
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch(Dispatchers.IO) {
            categoryRepository.deleteCategory(category)
            // deleteExpensesForCategory(category.id)
        }
    }

    private fun deleteExpensesForCategory(categoryId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            expenseRepository.getExpensesForCategory(categoryId)
                .collect { expenses ->
                    expenses.forEach { expense ->
                        expenseRepository.deleteExpense(expense)
                    }
                    loadMonthlyExpenses()
                }
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            expenseRepository.deleteExpense(expense)
            loadMonthlyExpenses()
        }
    }

    fun forceRefreshMonthlyExpenses() {
        loadMonthlyExpenses()
    }

    fun refreshAllData() {
        viewModelScope.launch {
            try {
                initializeData()
                //loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error refreshing all data", e)
            }
        }
    }


    fun updateCurrentMonth(year: Int, month: Int) {
        viewModelScope.launch {
            _currentYear.value = year
            _currentMonth.value = month

            // Clear existing expenses and reload for new month
            _expenses.value = emptyMap()
            loadExpensesForMonth(year, month)
        }
    }


    fun loadExpensesForMonth(year: Int, month: Int) {
        viewModelScope.launch {
            try {
                _currentYear.value = year
                _currentMonth.value = month

                // Clear existing expenses for the specific month
                _expenses.update { it.mapValues { (_, expenses) ->
                    expenses.filter { expense ->
                        val calendar = Calendar.getInstance().apply {
                            time = expense.date
                        }
                        calendar.get(Calendar.YEAR) == year &&
                                calendar.get(Calendar.MONTH) == month
                    }
                }}

                // Load expenses for each category for the specific month
                categories.value.forEach { category ->
                    loadExpensesForCategory(category.id)
                }
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading expenses for month", e)
            }
        }
    }
}*/

/*
class OutcomeViewModel(application: Application) : AndroidViewModel(application) {
    private val database: AppDatabase = AppDatabase.getDatabase(application)
    private val categoryRepository: CategoryRepository
    private val expenseRepository: ExpenseRepository
    private val PREFS_NAME = "ExpensesPrefs"
    private val MONTHLY_TOTAL_KEY = "monthly_total"
    private val sharedPreferenceoutcome = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // Current period tracking
    private val _currentYear = MutableStateFlow(Calendar.getInstance().get(Calendar.YEAR))
    private val _currentMonth = MutableStateFlow(Calendar.getInstance().get(Calendar.MONTH))
    val currentYear: StateFlow<Int> = _currentYear.asStateFlow()
    val currentMonth: StateFlow<Int> = _currentMonth.asStateFlow()

    private val sharedPreferences = application.getSharedPreferences("MonthTracker", Context.MODE_PRIVATE)
    private val currencyPreferences = application.getSharedPreferences("CurrencyPrefs", Context.MODE_PRIVATE)
    private var lastKnownCurrency = currencyPreferences.getString("LAST_CURRENCY", null)

    // Expenses state
    private val _expenses = MutableStateFlow<Map<String, List<Expense>>>(emptyMap())
    val expenses: StateFlow<Map<String, List<Expense>>> = _expenses.asStateFlow()

    // Initialize repositories first
    init {
        categoryRepository = CategoryRepository(database.categoryDao())
        expenseRepository = ExpenseRepository(database.expenseDao())

        // Single initialization block
        viewModelScope.launch {
            try {
                loadMonthlyExpenses()
                observeCurrencyChanges(getApplication())
                initializeData()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error in ViewModel initialization", e)
            }
        }
    }

    // Categories state - Add null safety
    val categories: StateFlow<List<Category>> = try {
        categoryRepository.allCategories
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )
    } catch (e: Exception) {
        Log.e("OutcomeViewModel", "Error initializing categories flow", e)
        MutableStateFlow(emptyList<Category>()).asStateFlow()
    }

    // Monthly total expenses with better error handling
    val monthlyTotalExpenses: StateFlow<Double> = try {
        combine(
            expenseRepository.getMonthlyTotalFlow(
                _currentYear.value.toString(),
                String.format("%02d", _currentMonth.value + 1)
            ),
            _currentYear,
            _currentMonth
        ) { total, year, month ->
            val key = "MONTHLY_TOTAL_${year}_${String.format("%02d", month + 1)}"
            sharedPreferenceoutcome.edit()
                .putFloat(key, total.toFloat())
                .apply()
            total
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            run {
                val currentKey = "MONTHLY_TOTAL_${_currentYear.value}_${String.format("%02d", _currentMonth.value + 1)}"
                sharedPreferenceoutcome.getFloat(currentKey, 0f).toDouble()
            }
        )
    } catch (e: Exception) {
        Log.e("OutcomeViewModel", "Error initializing monthly total flow", e)
        MutableStateFlow(0.0).asStateFlow()
    }

    // Fixed initializeData method
    private suspend fun initializeData() {
        try {
            loadMonthlyExpenses()

            // Use first() instead of collect() to avoid hanging
            val categoryList = categories.first()
            if (categoryList.isNotEmpty()) {
                categoryList.forEach { category ->
                    loadExpensesForCategory(category.id)
                }
            }
        } catch (e: Exception) {
            Log.e("OutcomeViewModel", "Error initializing data", e)
        }
    }

    private fun observeCurrencyChanges(application: Application) {
        viewModelScope.launch {
            try {
                while (isActive) { // Add isActive check for proper coroutine cancellation
                    val currentCurrency = CurrencyManager.getStoredCurrency(application)
                    if (lastKnownCurrency != currentCurrency) {
                        lastKnownCurrency = currentCurrency
                        currencyPreferences.edit().putString("LAST_CURRENCY", currentCurrency).apply()
                        loadMonthlyExpenses()
                    }
                    delay(500)
                }
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error observing currency changes", e)
            }
        }
    }

    fun loadMonthlyExpenses() {
        viewModelScope.launch {
            try {
                val yearStr = _currentYear.value.toString()
                val monthStr = String.format("%02d", _currentMonth.value + 1)
                val key = "MONTHLY_TOTAL_${yearStr}_${monthStr}"

                val expenses = withContext(Dispatchers.IO) {
                    expenseRepository.getExpensesForMonth(yearStr, monthStr)
                }

                val total = expenses.fold(0.0) { acc, expense -> acc + expense.amount }
                sharedPreferenceoutcome.edit()
                    .putFloat(key, total.toFloat())
                    .apply()

                Log.d("OutcomeViewModel", "Monthly total loaded: $total for $yearStr-$monthStr")
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading monthly total", e)
            }
        }
    }

    fun checkAndResetCategoriesForNewMonth() {
        val currentCalendar = Calendar.getInstance()
        val currentYear = currentCalendar.get(Calendar.YEAR)
        val currentMonth = currentCalendar.get(Calendar.MONTH)

        val storedYear = sharedPreferences.getInt("LAST_TRACKED_YEAR", -1)
        val storedMonth = sharedPreferences.getInt("LAST_TRACKED_MONTH", -1)

        if (storedYear == -1 || storedMonth == -1 ||
            storedYear != currentYear || storedMonth != currentMonth) {

            viewModelScope.launch {
                try {
                    // Delete only categories, keeping expenses intact
                    categoryRepository.deleteAllCategories()

                    // Update the tracking information
                    sharedPreferences.edit()
                        .putInt("LAST_TRACKED_YEAR", currentYear)
                        .putInt("LAST_TRACKED_MONTH", currentMonth)
                        .apply()

                    _currentYear.value = currentYear
                    _currentMonth.value = currentMonth

                    loadMonthlyExpenses()
                } catch (e: Exception) {
                    Log.e("OutcomeViewModel", "Error resetting categories for new month", e)
                }
            }
        }
    }

    fun addExpense(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                expenseRepository.insertExpense(expense)
                expense.categoryId?.let { loadExpensesForCategory(it) }
                loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error adding expense", e)
            }
        }
    }

    fun loadExpensesForCategory(categoryId: String) {
        viewModelScope.launch {
            try {
                expenseRepository.getExpensesForCategory(categoryId)
                    .catch { e ->
                        Log.e("OutcomeViewModel", "Error in flow for category $categoryId", e)
                        emit(emptyList())
                    }
                    .collect { allExpenses ->
                        // Filter expenses for selected month and year
                        val selectedMonthExpenses = allExpenses.filter { expense ->
                            val calendar = Calendar.getInstance().apply {
                                time = expense.date
                            }
                            val expenseYear = calendar.get(Calendar.YEAR)
                            val expenseMonth = calendar.get(Calendar.MONTH)

                            expenseYear == _currentYear.value && expenseMonth == _currentMonth.value
                        }
                        _expenses.update { currentExpenses ->
                            currentExpenses + (categoryId to selectedMonthExpenses)
                        }
                    }
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading expenses for category $categoryId", e)
                // Ensure we still update with empty list to prevent null references
                _expenses.update { currentExpenses ->
                    currentExpenses + (categoryId to emptyList())
                }
            }
        }
    }

    fun loadAllExpenses() {
        viewModelScope.launch {
            try {
                val categoryList = categories.first() // Use first() instead of value to ensure it's loaded
                categoryList.forEach { category ->
                    loadExpensesForCategory(category.id)
                }
                loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading all expenses", e)
            }
        }
    }

    fun addCategory(category: Category) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                categoryRepository.insertCategory(category)
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error adding category", e)
            }
        }
    }

    fun updateCategory(category: Category) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                categoryRepository.updateCategory(category)
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error updating category", e)
            }
        }
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                categoryRepository.deleteCategory(category)
                // Optionally delete expenses for category
                // deleteExpensesForCategory(category.id)
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error deleting category", e)
            }
        }
    }

    private fun deleteExpensesForCategory(categoryId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                expenseRepository.getExpensesForCategory(categoryId)
                    .first() // Use first() to get current expenses
                    .forEach { expense ->
                        expenseRepository.deleteExpense(expense)
                    }
                loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error deleting expenses for category", e)
            }
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                expenseRepository.deleteExpense(expense)
                loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error deleting expense", e)
            }
        }
    }

    fun forceRefreshMonthlyExpenses() {
        loadMonthlyExpenses()
    }

    fun refreshAllData() {
        viewModelScope.launch {
            try {
                initializeData()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error refreshing all data", e)
            }
        }
    }

    fun updateCurrentMonth(year: Int, month: Int) {
        viewModelScope.launch {
            try {
                _currentYear.value = year
                _currentMonth.value = month

                // Clear existing expenses and reload for new month
                _expenses.value = emptyMap()
                loadExpensesForMonth(year, month)
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error updating current month", e)
            }
        }
    }

    fun loadExpensesForMonth(year: Int, month: Int) {
        viewModelScope.launch {
            try {
                _currentYear.value = year
                _currentMonth.value = month

                // Clear existing expenses for the specific month
                _expenses.update { it.mapValues { (_, expenses) ->
                    expenses.filter { expense ->
                        val calendar = Calendar.getInstance().apply {
                            time = expense.date
                        }
                        calendar.get(Calendar.YEAR) == year &&
                                calendar.get(Calendar.MONTH) == month
                    }
                }}

                // Load expenses for each category for the specific month
                val categoryList = categories.first()
                categoryList.forEach { category ->
                    loadExpensesForCategory(category.id)
                }
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading expenses for month", e)
            }
        }
    }
}
*/
class OutcomeViewModel(application: Application) : AndroidViewModel(application) {
    private val database: AppDatabase = AppDatabase.getDatabase(application)
    private val categoryRepository: CategoryRepository
    private val expenseRepository: ExpenseRepository
    private val PREFS_NAME = "ExpensesPrefs"
    private val MONTHLY_TOTAL_KEY = "monthly_total"
    private val sharedPreferenceoutcome = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // Current period tracking
    private val _currentYear = MutableStateFlow(Calendar.getInstance().get(Calendar.YEAR))
    private val _currentMonth = MutableStateFlow(Calendar.getInstance().get(Calendar.MONTH))
    val currentYear: StateFlow<Int> = _currentYear.asStateFlow()
    val currentMonth: StateFlow<Int> = _currentMonth.asStateFlow()

    private val sharedPreferences = application.getSharedPreferences("MonthTracker", Context.MODE_PRIVATE)
    private val currencyPreferences = application.getSharedPreferences("CurrencyPrefs", Context.MODE_PRIVATE)
    private var lastKnownCurrency = currencyPreferences.getString("LAST_CURRENCY", null)

    // Expenses state
    private val _expenses = MutableStateFlow<Map<String, List<Expense>>>(emptyMap())
    val expenses: StateFlow<Map<String, List<Expense>>> = _expenses.asStateFlow()

    // Initialize repositories first
    init {
        categoryRepository = CategoryRepository(database.categoryDao())
        expenseRepository = ExpenseRepository(database.expenseDao())
    }

    // Categories state with proper null safety and initialization check
    val categories: StateFlow<List<Category>> = categoryRepository.allCategories
        .catch { e ->
            Log.e("OutcomeViewModel", "Error in categories flow", e)
            emit(emptyList())
        }
        .stateIn(
            viewModelScope,
            SharingStarted.Lazily, // Changed from WhileSubscribed to Lazily
            emptyList()
        )

    // Monthly total expenses with better error handling
    val monthlyTotalExpenses: StateFlow<Double> = combine(
        expenseRepository.getMonthlyTotalFlow(
            _currentYear.value.toString(),
            String.format("%02d", _currentMonth.value + 1)
        ),
        _currentYear,
        _currentMonth
    ) { total, year, month ->
        val key = "MONTHLY_TOTAL_${year}_${String.format("%02d", month + 1)}"
        sharedPreferenceoutcome.edit()
            .putFloat(key, total.toFloat())
            .apply()
        total
    }.catch { e ->
        Log.e("OutcomeViewModel", "Error in monthly total flow", e)
        emit(0.0)
    }.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        run {
            val currentKey = "MONTHLY_TOTAL_${_currentYear.value}_${String.format("%02d", _currentMonth.value + 1)}"
            sharedPreferenceoutcome.getFloat(currentKey, 0f).toDouble()
        }
    )

    // Delayed initialization to ensure everything is ready
    init {
        viewModelScope.launch {
            try {
                Log.d("OutcomeViewModel", "Starting delayed initialization")

                // Add delay to ensure repositories are fully initialized
                delay(100)

                // Start basic operations first
                loadMonthlyExpenses()
                observeCurrencyChanges(getApplication())

                // Wait for categories to be available with fallback
                try {
                    withTimeout(3000) {
                        categories.first { categoryList ->
                            Log.d("OutcomeViewModel", "Categories loaded: ${categoryList.size}")
                            categoryList.isNotEmpty()
                        }
                    }
                    initializeData()
                } catch (e: TimeoutCancellationException) {
                    Log.w("OutcomeViewModel", "Categories not loaded within timeout, continuing without full initialization")
                }

            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error in ViewModel initialization", e)
                // Continue with partial initialization even if some parts fail
                loadMonthlyExpenses()
            }
        }
    }

    // Fixed initializeData method with better error handling
    private suspend fun initializeData() {
        try {
            Log.d("OutcomeViewModel", "Starting data initialization")
            loadMonthlyExpenses()

            // Use timeout to prevent hanging and add null safety
            withTimeout(5000) { // 5 second timeout
                val categoryList = categories.firstOrNull() ?: emptyList()
                Log.d("OutcomeViewModel", "Loaded ${categoryList.size} categories for initialization")

                if (categoryList.isNotEmpty()) {
                    categoryList.forEach { category ->
                        try {
                            Log.d("OutcomeViewModel", "Loading expenses for category: ${category.id}")
                            loadExpensesForCategory(category.id)
                        } catch (e: Exception) {
                            Log.e("OutcomeViewModel", "Error loading expenses for category ${category.id}", e)
                        }
                    }
                } else {
                    Log.w("OutcomeViewModel", "No categories found during initialization")
                }
            }
            Log.d("OutcomeViewModel", "Data initialization completed")
        } catch (e: TimeoutCancellationException) {
            Log.w("OutcomeViewModel", "Timeout waiting for categories, continuing with partial initialization")
        } catch (e: Exception) {
            Log.e("OutcomeViewModel", "Error initializing data", e)
        }
    }

    private fun observeCurrencyChanges(application: Application) {
        viewModelScope.launch {
            try {
                while (isActive) {
                    val currentCurrency = CurrencyManager.getStoredCurrency(application)
                    if (lastKnownCurrency != currentCurrency) {
                        lastKnownCurrency = currentCurrency
                        currencyPreferences.edit().putString("LAST_CURRENCY", currentCurrency).apply()
                        loadMonthlyExpenses()
                    }
                    delay(500)
                }
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error observing currency changes", e)
            }
        }
    }

    fun loadMonthlyExpenses() {
        viewModelScope.launch {
            try {
                val yearStr = _currentYear.value.toString()
                val monthStr = String.format("%02d", _currentMonth.value + 1)
                val key = "MONTHLY_TOTAL_${yearStr}_${monthStr}"

                val expenses = withContext(Dispatchers.IO) {
                    expenseRepository.getExpensesForMonth(yearStr, monthStr)
                }

                val total = expenses.fold(0.0) { acc, expense -> acc + expense.amount }
                sharedPreferenceoutcome.edit()
                    .putFloat(key, total.toFloat())
                    .apply()

                Log.d("OutcomeViewModel", "Monthly total loaded: $total for $yearStr-$monthStr")
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading monthly total", e)
            }
        }
    }

    fun checkAndResetCategoriesForNewMonth() {
        val currentCalendar = Calendar.getInstance()
        val currentYear = currentCalendar.get(Calendar.YEAR)
        val currentMonth = currentCalendar.get(Calendar.MONTH)

        val storedYear = sharedPreferences.getInt("LAST_TRACKED_YEAR", -1)
        val storedMonth = sharedPreferences.getInt("LAST_TRACKED_MONTH", -1)

        if (storedYear == -1 || storedMonth == -1 ||
            storedYear != currentYear || storedMonth != currentMonth) {

            viewModelScope.launch {
                try {
                    // Delete only categories, keeping expenses intact
                    categoryRepository.deleteAllCategories()

                    // Update the tracking information
                    sharedPreferences.edit()
                        .putInt("LAST_TRACKED_YEAR", currentYear)
                        .putInt("LAST_TRACKED_MONTH", currentMonth)
                        .apply()

                    _currentYear.value = currentYear
                    _currentMonth.value = currentMonth

                    loadMonthlyExpenses()
                } catch (e: Exception) {
                    Log.e("OutcomeViewModel", "Error resetting categories for new month", e)
                }
            }
        }
    }

    fun addExpense(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                expenseRepository.insertExpense(expense)
                expense.categoryId?.let { loadExpensesForCategory(it) }
                loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error adding expense", e)
            }
        }
    }

    fun loadExpensesForCategory(categoryId: String) {
        viewModelScope.launch {
            try {
                expenseRepository.getExpensesForCategory(categoryId)
                    .catch { e ->
                        Log.e("OutcomeViewModel", "Error in flow for category $categoryId", e)
                        emit(emptyList())
                    }
                    .collect { allExpenses ->
                        // Filter expenses for selected month and year
                        val selectedMonthExpenses = allExpenses.filter { expense ->
                            val calendar = Calendar.getInstance().apply {
                                time = expense.date
                            }
                            val expenseYear = calendar.get(Calendar.YEAR)
                            val expenseMonth = calendar.get(Calendar.MONTH)

                            expenseYear == _currentYear.value && expenseMonth == _currentMonth.value
                        }
                        _expenses.update { currentExpenses ->
                            currentExpenses + (categoryId to selectedMonthExpenses)
                        }
                    }
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading expenses for category $categoryId", e)
                // Ensure we still update with empty list to prevent null references
                _expenses.update { currentExpenses ->
                    currentExpenses + (categoryId to emptyList())
                }
            }
        }
    }

    fun loadAllExpenses() {
        viewModelScope.launch {
            try {
                // Add timeout and better error handling
                withTimeout(10000) {
                    val categoryList = categories.firstOrNull() ?: emptyList()
                    categoryList.forEach { category ->
                        loadExpensesForCategory(category.id)
                    }
                    loadMonthlyExpenses()
                }
            } catch (e: TimeoutCancellationException) {
                Log.w("OutcomeViewModel", "Timeout loading all expenses")
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading all expenses", e)
            }
        }
    }

    fun addCategory(category: Category) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                categoryRepository.insertCategory(category)
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error adding category", e)
            }
        }
    }

    fun updateCategory(category: Category) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                categoryRepository.updateCategory(category)
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error updating category", e)
            }
        }
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                categoryRepository.deleteCategory(category)
                // Optionally delete expenses for category
                // deleteExpensesForCategory(category.id)
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error deleting category", e)
            }
        }
    }

    private fun deleteExpensesForCategory(categoryId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val expenses = expenseRepository.getExpensesForCategory(categoryId).firstOrNull() ?: emptyList()
                expenses.forEach { expense ->
                    expenseRepository.deleteExpense(expense)
                }
                loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error deleting expenses for category", e)
            }
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                expenseRepository.deleteExpense(expense)
                loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error deleting expense", e)
            }
        }
    }

    fun forceRefreshMonthlyExpenses() {
        loadMonthlyExpenses()
    }

    fun refreshAllData() {
        viewModelScope.launch {
            try {
                initializeData()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error refreshing all data", e)
            }
        }
    }

    fun updateCurrentMonth(year: Int, month: Int) {
        viewModelScope.launch {
            try {
                _currentYear.value = year
                _currentMonth.value = month

                // Clear existing expenses and reload for new month
                _expenses.value = emptyMap()
                loadExpensesForMonth(year, month)
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error updating current month", e)
            }
        }
    }

    fun loadExpensesForMonth(year: Int, month: Int) {
        viewModelScope.launch {
            try {
                _currentYear.value = year
                _currentMonth.value = month

                // Clear existing expenses for the specific month
                _expenses.update { it.mapValues { (_, expenses) ->
                    expenses.filter { expense ->
                        val calendar = Calendar.getInstance().apply {
                            time = expense.date
                        }
                        calendar.get(Calendar.YEAR) == year &&
                                calendar.get(Calendar.MONTH) == month
                    }
                }}

                // Load expenses for each category for the specific month
                val categoryList = categories.firstOrNull() ?: emptyList()
                categoryList.forEach { category ->
                    loadExpensesForCategory(category.id)
                }
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error loading expenses for month", e)
            }
        }
    }

    fun updateExpense(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                expenseRepository.updateExpense(expense) // You need to add this to repository
                expense.categoryId?.let { loadExpensesForCategory(it) }
                loadMonthlyExpenses()
            } catch (e: Exception) {
                Log.e("OutcomeViewModel", "Error updating expense", e)
            }
        }
    }
}
