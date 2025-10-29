package com.rabapp.mybudget

import android.R.attr.description
import android.R.attr.name
import android.R.attr.type
import android.app.Application
import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.compose.material3.*

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.material.progressindicator.LinearProgressIndicator
import java.text.SimpleDateFormat
import java.util.Currency
import java.util.Date
import java.util.Locale
import java.util.UUID
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathNode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import java.util.Calendar


/*@Composable
fun OutcomeScreen() {
    val context = LocalContext.current
    val isArabic = LocaleUtils.isArabic(context)
    val layoutDirection = if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        val viewModel: OutcomeViewModel = viewModel(
            factory = OutcomeViewModelFactory(context.applicationContext as Application)
        )

        val categories by viewModel.categories.collectAsState()
        var showAddDialog by remember { mutableStateOf(false) }
        var showEditDialog by remember { mutableStateOf(false) }
        var showAddExpenseDialog by remember { mutableStateOf(false) }
        var selectedCategory by remember { mutableStateOf<Category?>(null) }
        var selectedCategoryForExpense by remember { mutableStateOf<Category?>(null) }
        var showDeleteConfirmationDialog by remember { mutableStateOf(false) }
        var categoryToDelete by remember { mutableStateOf<Category?>(null) }

        val expenses by viewModel.expenses.collectAsState()
        val currentCurrency = rememberCurrency()
       *//* val currencySymbol = remember(currentCurrency) {
            SettingActivity.CURRENCY_SYMBOLS[currentCurrency] ?: "$"
        }*//*

        // Check and reset data when screen loads


        val currencySymbol = remember(currentCurrency) {
            // Update this line to use CurrencyManager.CURRENCY_SYMBOLS
            CurrencyManager.getCurrencySymbol(context)
        }
        val locale = if (isArabic) Locale("ar") else Locale.getDefault()
        val monthFormat = remember { SimpleDateFormat("MMMM", locale) }
        LaunchedEffect(Unit) {
            val currentYear = Calendar.getInstance().get(Calendar.YEAR)
            val currentMonth = Calendar.getInstance().get(Calendar.MONTH)

           // viewModel.checkAndResetCategoriesForNewMonth()
            viewModel.updateCurrentMonth(currentYear, currentMonth)
        }
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 80.dp), // Increased bottom padding
                modifier = Modifier.fillMaxSize()// Adjust padding for banner ad
            ) {
                // Month and Year Header
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = monthFormat.format(Date()).uppercase(),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = SimpleDateFormat("yyyy", Locale.getDefault())
                                    .format(Date()),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Empty State
                if (categories.isEmpty()) {
                 *//*   item {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = stringResource(id = R.string.no_categories_yet),
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.Gray
                            )
                            Text(
                                text = stringResource(id = R.string.click_to_add_categories),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Gray
                            )
                        }
                    }*//*

                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = stringResource(id = R.string.no_categories_yet),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.Gray
                                )
                                Text(
                                    text = stringResource(id = R.string.click_to_add_categories),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }

                // Categories
                items(categories.filter { it.isCategory }) { category ->
                    LaunchedEffect(category.id) {
                        viewModel.loadExpensesForCategory(category.id)
                    }
                   *//* CategoryCard(
                        category = category,
                        currencySymbol = currencySymbol,
                        onEdit = {
                            selectedCategory = it
                            showEditDialog = true
                        },
                        onDelete = { categoryToDelete ->
                            viewModel.deleteCategory(categoryToDelete)
                        },
                        onAddExpense = { selectedCat ->
                            selectedCategoryForExpense = selectedCat
                            showAddExpenseDialog = true
                        },
                        expenses = expenses[category.id].orEmpty()
                    )*//*

                    CategoryCard(
                        category = category,
                        currencySymbol = currencySymbol,
                        onEdit = {
                            selectedCategory = it
                            showEditDialog = true
                        },
                        onDelete = { category ->
                            showDeleteConfirmationDialog = true
                            categoryToDelete = category
                        },
                        onAddExpense = { selectedCat ->
                            selectedCategoryForExpense = selectedCat
                            showAddExpenseDialog = true
                        },
                        expenses = expenses[category.id].orEmpty()
                    )

                }
            }

            // Floating Action Button
         *//*   FloatingActionButton(
                onClick = { showAddDialog = true },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 16.dp, bottom = 16.dp) // Adjusted for banner ad
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Category"
                )
            }*//*
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 50.dp) // Adjust this value based on your banner ad height
            ) {
                // Your existing LazyColumn content here

                // Modified FloatingActionButton implementation
                FloatingActionButton(
                    onClick = {
                        showAddDialog = true
                        // Add debug log to verify click
                        Log.d("OutcomeScreen", "FAB clicked")
                    },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 16.dp, bottom = 16.dp)
                        .zIndex(1f) // Ensure FAB stays on top
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Category"
                    )
                }
            }
            // Banner Ad at Bottom
            BannerAdView(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
            )

            // Add Category Dialog
            if (showAddDialog) {
                AddCategoryDialog(
                    type = TransactionType.OUTCOME,
                    currencySymbol = currencySymbol,
                    onDismiss = { showAddDialog = false },
                    onAdd = { name, amount ->
                        val newCategory = Category(
                            id = UUID.randomUUID().toString(),
                            name = name,
                            amount = amount,
                            type = TransactionType.OUTCOME,
                            date = Date(),
                            isCategory = true
                        )
                        viewModel.addCategory(newCategory)
                        showAddDialog = false
                    }
                )
            }

            // Edit Dialog
            if (showEditDialog && selectedCategory != null) {
                AddCategoryDialog(
                    type = TransactionType.OUTCOME,
                    currencySymbol = currencySymbol,
                    initialName = selectedCategory?.name ?: "",
                    initialAmount = selectedCategory?.amount?.toString() ?: "",
                    onDismiss = {
                        showEditDialog = false
                        selectedCategory = null
                    },
                    onAdd = { name, amount ->
                        selectedCategory?.let { category ->
                            val updatedCategory = category.copy(
                                name = name,
                                amount = amount
                            )
                            viewModel.updateCategory(updatedCategory)
                        }
                        showEditDialog = false
                        selectedCategory = null
                    }
                )
            }

            // Add Expense Dialog
            if (showAddExpenseDialog && selectedCategoryForExpense != null) {
                AddExpenseToCategory(
                    categoryName = selectedCategoryForExpense?.name ?: "",
                    currencySymbol = currencySymbol,
                    onDismiss = {
                        showAddExpenseDialog = false
                        selectedCategoryForExpense = null
                    },
                    onAdd = { description, amount ->
                        selectedCategoryForExpense?.let { category ->
                            if (amount > category.amount) {
                                Toast.makeText(
                                    context,
                                    context.getString(
                                        R.string.no_enough_money,
                                        category.name,
                                        category.amount
                                    ),
                                    Toast.LENGTH_LONG
                                ).show()
                                return@let
                            }
                            val newExpense = Expense(
                                id = UUID.randomUUID().toString(),
                                description = description,
                                amount = amount,
                                date = Date(),
                                categoryId = selectedCategoryForExpense?.id ?: ""
                            )
                            viewModel.addExpense(newExpense)
                        }
                        showAddExpenseDialog = false
                        selectedCategoryForExpense = null
                    }
                )
            }

            if (showDeleteConfirmationDialog && categoryToDelete != null) {
                AlertDialog(
                    onDismissRequest = {
                        showDeleteConfirmationDialog = false
                        categoryToDelete = null
                    },
                    title = {
                        Text(
                            text = stringResource(id = R.string.confirm_delete_category_title),
                            style = MaterialTheme.typography.titleMedium
                        )
                    },
                    text = {
                        Text(
                            text = stringResource(
                                id = R.string.confirm_delete_category_message,
                                categoryToDelete?.name ?: ""
                            ),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                categoryToDelete?.let { category ->
                                    viewModel.deleteCategory(category)
                                }
                                showDeleteConfirmationDialog = false
                                categoryToDelete = null
                            }
                        ) {
                            Text(stringResource(id = R.string.Delete))
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                showDeleteConfirmationDialog = false
                                categoryToDelete = null
                            }
                        ) {
                            Text(stringResource(id = R.string.Cancel))
                        }
                    }
                )
            }
        }
    }
}*/

@Composable
fun OutcomeScreen() {
    val context = LocalContext.current
    val currentLanguage = LocaleUtils.getCurrentLanguage(context)
    val isArabic = currentLanguage == "ar"
    val layoutDirection = if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        val viewModel: OutcomeViewModel = viewModel(
            factory = OutcomeViewModelFactory(context.applicationContext as Application)
        )

        val categories by viewModel.categories.collectAsState()
        var showAddDialog by remember { mutableStateOf(false) }
        var showEditDialog by remember { mutableStateOf(false) }
        var showAddExpenseDialog by remember { mutableStateOf(false) }
        var selectedCategory by remember { mutableStateOf<Category?>(null) }
        var selectedCategoryForExpense by remember { mutableStateOf<Category?>(null) }
        var showDeleteConfirmationDialog by remember { mutableStateOf(false) }
        var categoryToDelete by remember { mutableStateOf<Category?>(null) }

        // Add new states for expense management
        var showEditExpenseDialog by remember { mutableStateOf(false) }
        var selectedExpense by remember { mutableStateOf<Expense?>(null) }
        var showDeleteExpenseConfirmationDialog by remember { mutableStateOf(false) }
        var expenseToDelete by remember { mutableStateOf<Expense?>(null) }

        val expenses by viewModel.expenses.collectAsState()
        val currentCurrency = rememberCurrency()

        val currencySymbol = remember(currentCurrency) {
            CurrencyManager.getCurrencySymbol(context)
        }
        val locale = if (isArabic) Locale("ar") else Locale.getDefault()
        val monthFormat = remember { SimpleDateFormat("MMMM", locale) }

        LaunchedEffect(Unit) {
            val currentYear = Calendar.getInstance().get(Calendar.YEAR)
            val currentMonth = Calendar.getInstance().get(Calendar.MONTH)
            viewModel.updateCurrentMonth(currentYear, currentMonth)
        }

        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 80.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                // Month and Year Header
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = monthFormat.format(Date()).uppercase(),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = SimpleDateFormat("yyyy", Locale.getDefault())
                                    .format(Date()),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Empty State
                if (categories.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = BudgetLocalizedStrings.getString("no_categories_yet", context),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.Gray
                                )
                                Text(
                                    text = BudgetLocalizedStrings.getString("click_to_add_categories", context),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }

                // Categories
                items(categories.filter { it.isCategory }) { category ->
                    LaunchedEffect(category.id) {
                        viewModel.loadExpensesForCategory(category.id)
                    }
                    CategoryCard(
                        category = category,
                        currencySymbol = currencySymbol,
                        context = context,
                        onEdit = {
                            selectedCategory = it
                            showEditDialog = true
                        },
                        onDelete = { category ->
                            showDeleteConfirmationDialog = true
                            categoryToDelete = category
                        },
                        onAddExpense = { selectedCat ->
                            selectedCategoryForExpense = selectedCat
                            showAddExpenseDialog = true
                        },
                        // Add expense management callbacks
                        onEditExpense = { expense ->
                            selectedExpense = expense
                            showEditExpenseDialog = true
                        },
                        onDeleteExpense = { expense ->
                            expenseToDelete = expense
                            showDeleteExpenseConfirmationDialog = true
                        },
                        expenses = expenses[category.id].orEmpty()
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 80.dp)
            ) {
                FloatingActionButton(
                    onClick = {
                        showAddDialog = true
                        Log.d("OutcomeScreen", "FAB clicked")
                    },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Category"
                    )
                }
            }

            // Banner Ad at Bottom


            // Existing dialogs remain the same...
            // Add Category Dialog
            if (showAddDialog) {
                AddCategoryDialog(
                    type = TransactionType.OUTCOME,
                    currencySymbol = currencySymbol,
                    onDismiss = { showAddDialog = false },
                    onAdd = { name, amount ->
                        val newCategory = Category(
                            id = UUID.randomUUID().toString(),
                            name = name,
                            amount = amount,
                            type = TransactionType.OUTCOME,
                            date = Date(),
                            isCategory = true
                        )
                        viewModel.addCategory(newCategory)
                        showAddDialog = false
                    }
                )
            }

            // Edit Dialog
            if (showEditDialog && selectedCategory != null) {
                AddCategoryDialog(
                    type = TransactionType.OUTCOME,
                    currencySymbol = currencySymbol,
                    initialName = selectedCategory?.name ?: "",
                    initialAmount = selectedCategory?.amount?.toString() ?: "",
                    onDismiss = {
                        showEditDialog = false
                        selectedCategory = null
                    },
                    onAdd = { name, amount ->
                        selectedCategory?.let { category ->
                            val updatedCategory = category.copy(
                                name = name,
                                amount = amount
                            )
                            viewModel.updateCategory(updatedCategory)
                        }
                        showEditDialog = false
                        selectedCategory = null
                    }
                )
            }

            // Add Expense Dialog
            if (showAddExpenseDialog && selectedCategoryForExpense != null) {
                AddExpenseToCategory(
                    categoryName = selectedCategoryForExpense?.name ?: "",
                    currencySymbol = currencySymbol,
                    onDismiss = {
                        showAddExpenseDialog = false
                        selectedCategoryForExpense = null
                    },
                    onAdd = { description, amount ->
                        selectedCategoryForExpense?.let { category ->
                            if (amount > category.amount) {
                                Toast.makeText(
                                    context,
                                    BudgetLocalizedStrings.getString("no_enough_money", context)
                                        .format(category.name, category.amount),
                                    Toast.LENGTH_LONG
                                ).show()
                                return@let
                            }
                            val newExpense = Expense(
                                id = UUID.randomUUID().toString(),
                                description = description,
                                amount = amount,
                                date = Date(),
                                categoryId = selectedCategoryForExpense?.id ?: ""
                            )
                            viewModel.addExpense(newExpense)
                        }
                        showAddExpenseDialog = false
                        selectedCategoryForExpense = null
                    }
                )
            }

            // NEW: Edit Expense Dialog
            if (showEditExpenseDialog && selectedExpense != null) {
                AddExpenseToCategory(
                    categoryName = "Edit Expense", // You might want to get the actual category name
                    currencySymbol = currencySymbol,
                    initialDescription = selectedExpense?.description ?: "",
                    initialAmount = selectedExpense?.amount?.toString() ?: "",
                    onDismiss = {
                        showEditExpenseDialog = false
                        selectedExpense = null
                    },
                    onAdd = { description, amount ->
                        selectedExpense?.let { expense ->
                            val updatedExpense = expense.copy(
                                description = description,
                                amount = amount
                            )
                            viewModel.updateExpense(updatedExpense) // You'll need to add this method to ViewModel
                        }
                        showEditExpenseDialog = false
                        selectedExpense = null
                    }
                )
            }

            // Category delete confirmation dialog (existing)
            if (showDeleteConfirmationDialog && categoryToDelete != null) {
                AlertDialog(
                    onDismissRequest = {
                        showDeleteConfirmationDialog = false
                        categoryToDelete = null
                    },
                    title = {
                        Text(
                            text = BudgetLocalizedStrings.getString("confirm_delete_category_title", context),
                            style = MaterialTheme.typography.titleMedium
                        )
                    },
                    text = {
                        Text(
                            text = BudgetLocalizedStrings.getString("confirm_delete_category_message", context)
                                .format(categoryToDelete?.name ?: ""),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                categoryToDelete?.let { category ->
                                    viewModel.deleteCategory(category)
                                }
                                showDeleteConfirmationDialog = false
                                categoryToDelete = null
                            }
                        ) {
                            Text(BudgetLocalizedStrings.getString("delete", context))
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                showDeleteConfirmationDialog = false
                                categoryToDelete = null
                            }
                        ) {
                            Text(BudgetLocalizedStrings.getString("cancel", context))
                        }
                    }
                )
            }

            // NEW: Expense delete confirmation dialog
            if (showDeleteExpenseConfirmationDialog && expenseToDelete != null) {
                AlertDialog(
                    onDismissRequest = {
                        showDeleteExpenseConfirmationDialog = false
                        expenseToDelete = null
                    },
                    title = {
                        Text(
                            text = BudgetLocalizedStrings.getString("confirm_delete_expense_title", context),
                            style = MaterialTheme.typography.titleMedium
                        )
                    },
                    text = {
                        Text(
                            text = BudgetLocalizedStrings.getString("confirm_delete_expense_message", context)
                                .format(expenseToDelete?.description ?: ""),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                expenseToDelete?.let { expense ->
                                    viewModel.deleteExpense(expense)
                                }
                                showDeleteExpenseConfirmationDialog = false
                                expenseToDelete = null
                            }
                        ) {
                            Text(BudgetLocalizedStrings.getString("delete", context))
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                showDeleteExpenseConfirmationDialog = false
                                expenseToDelete = null
                            }
                        ) {
                            Text(BudgetLocalizedStrings.getString("cancel", context))
                        }
                    }
                )
            }
        }
    }
}




/*@Composable
fun CategoryCard(
    category: Category,
    currencySymbol: String,
    onEdit: (Category) -> Unit,
    onDelete: (Category) -> Unit,
    onAddExpense: ((Category) -> Unit)? = null,
    expenses: List<Expense> = emptyList()
) {
    val context = LocalContext.current
    val isArabic = LocaleUtils.isArabic(context)
    val locale = if (isArabic) Locale("ar") else Locale.getDefault()
    val dateFormat = remember { SimpleDateFormat("MMM dd, yyyy", locale) }
    var isExpanded by remember { mutableStateOf(false) }

    // Add layout direction based on language
    CompositionLocalProvider(
        LocalLayoutDirection provides
                if (isArabic) LayoutDirection.Rtl
                else LayoutDirection.Ltr
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)  // Add horizontal padding
                .padding(vertical = 8.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFBE9E7) // Light red background
            )
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left/Right side depending on language
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        // Expand/Collapse Icon Button
                        IconButton(
                            onClick = { isExpanded = !isExpanded }
                        ) {
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = if (isExpanded) "Collapse" else "Expand",
                                tint = Color(0xFFE64A19)
                            )
                        }

                        // Category Name and Date
                        Column(
                            horizontalAlignment = Alignment.Start
                        ) {
                            Text(
                                text = category.name,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontSize = 15.sp  // You can adjust this value as needed
                                ),
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFD32F2F)
                            )
                            Text(
                                text = dateFormat.format(category.date),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF757575)
                            )
                        }
                    }

                    // Right/Left side depending on language
                    Column(
                        horizontalAlignment = Alignment.End
                    ) {
                        // Calculate expenses and remaining amount
                        val initialAmount = category.amount
                        val totalExpenses = expenses.sumOf { it.amount }
                        val remainingAmount = initialAmount - totalExpenses

                        // Expenses display with RTL/LTR consideration
                        Text(
                            text = "$currencySymbol ${String.format("%.0f", totalExpenses)} / $currencySymbol ${String.format("%.0f", category.amount)}",
                            style = MaterialTheme.typography.titleMedium,
                            color = if (remainingAmount < 0) Color(0xFFD32F2F) else Color(0xFF388E3C),
                            fontWeight = FontWeight.Bold
                        )

                        // Progress Indicator
                        LinearProgressIndicator(
                            progress = (totalExpenses / initialAmount).toFloat().coerceIn(0f, 1f),
                            modifier = Modifier
                                .width(100.dp)
                                .padding(vertical = 4.dp),
                            color = if (remainingAmount < 0) Color(0xFFD32F2F) else Color(0xFF388E3C)
                        )

                        // Action Buttons Row
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Edit Button
                            IconButton(
                                onClick = { onEdit(category) }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Edit category",
                                    tint = Color(0xFFE64A19),
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            // Delete Button
                            IconButton(
                                onClick = { onDelete(category) }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Delete category",
                                    tint = Color(0xFFC62828),
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            // Add Expense Button
                            if (onAddExpense != null) {
                                FilledIconButton(
                                    onClick = { onAddExpense(category) },
                                    modifier = Modifier.size(32.dp),
                                    shape = CircleShape,
                                    colors = IconButtonDefaults.filledIconButtonColors(
                                        containerColor = Color(0xFFE64A19),
                                        contentColor = Color.White
                                    )
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Add expense to ${category.name}",
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Expandable Expenses List
                AnimatedVisibility(
                    visible = isExpanded,
                    enter = expandVertically(),
                    exit = shrinkVertically()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 56.dp, end = 16.dp, bottom = 16.dp)
                    ) {
                        if (expenses.isEmpty()) {
                            Text(
                                text = stringResource(id = R.string.no_expenses_yet),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF757575),
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        } else {
                            expenses.forEach { expense ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = expense.description,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFFD32F2F)
                                        )
                                        Text(
                                            text = SimpleDateFormat("MMM dd", locale)
                                                .format(expense.date),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFF757575)
                                        )
                                    }
                                    Text(
                                        text = "$currencySymbol ${String.format("%.0f", expense.amount)}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color(0xFFC62828)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}*/

@Composable
fun CategoryCard(
    category: Category,
    currencySymbol: String,
    context: Context,
    onEdit: (Category) -> Unit,
    onDelete: (Category) -> Unit,
    onAddExpense: ((Category) -> Unit)? = null,
    onEditExpense: ((Expense) -> Unit)? = null,  // Add this
    onDeleteExpense: ((Expense) -> Unit)? = null, // Add this
    expenses: List<Expense> = emptyList()
) {
    val isArabic = BudgetLocalizedStrings.isRTL(context)
    val locale = if (isArabic) Locale("ar") else Locale.getDefault()
    val dateFormat = remember { SimpleDateFormat("MMM dd, yyyy", locale) }
    var isExpanded by remember { mutableStateOf(false) }

    CompositionLocalProvider(
        LocalLayoutDirection provides
                if (isArabic) LayoutDirection.Rtl
                else LayoutDirection.Ltr
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(vertical = 8.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFBE9E7)
            )
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        IconButton(
                            onClick = { isExpanded = !isExpanded }
                        ) {
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = if (isExpanded) "Collapse" else "Expand",
                                tint = Color(0xFFE64A19)
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.Start
                        ) {
                            Text(
                                text = category.name,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontSize = 15.sp
                                ),
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFD32F2F)
                            )
                            Text(
                                text = dateFormat.format(category.date),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF757575)
                            )
                        }
                    }

                    Column(
                        horizontalAlignment = Alignment.End
                    ) {
                        val initialAmount = category.amount
                        val totalExpenses = expenses.sumOf { it.amount }
                        val remainingAmount = initialAmount - totalExpenses

                        Text(
                            text = "$currencySymbol ${String.format("%.0f", totalExpenses)} / $currencySymbol ${String.format("%.0f", category.amount)}",
                            style = MaterialTheme.typography.titleMedium,
                            color = if (remainingAmount < 0) Color(0xFFD32F2F) else Color(0xFF388E3C),
                            fontWeight = FontWeight.Bold
                        )

                        LinearProgressIndicator(
                            progress = (totalExpenses / initialAmount).toFloat().coerceIn(0f, 1f),
                            modifier = Modifier
                                .width(100.dp)
                                .padding(vertical = 4.dp),
                            color = if (remainingAmount < 0) Color(0xFFD32F2F) else Color(0xFF388E3C)
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = { onEdit(category) }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = BudgetLocalizedStrings.getString("edit", context),
                                    tint = Color(0xFFE64A19),
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            IconButton(
                                onClick = { onDelete(category) }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = BudgetLocalizedStrings.getString("delete", context),
                                    tint = Color(0xFFC62828),
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            if (onAddExpense != null) {
                                FilledIconButton(
                                    onClick = { onAddExpense(category) },
                                    modifier = Modifier.size(32.dp),
                                    shape = CircleShape,
                                    colors = IconButtonDefaults.filledIconButtonColors(
                                        containerColor = Color(0xFFE64A19),
                                        contentColor = Color.White
                                    )
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = BudgetLocalizedStrings.getString("add", context),
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                AnimatedVisibility(
                    visible = isExpanded,
                    enter = expandVertically(),
                    exit = shrinkVertically()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 56.dp, end = 16.dp, bottom = 16.dp)
                    ) {
                        if (expenses.isEmpty()) {
                            Text(
                                text = BudgetLocalizedStrings.getString("no_expenses_yet", context),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF757575),
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        } else {
                            expenses.forEach { expense ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            text = expense.description,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFFD32F2F)
                                        )
                                        Text(
                                            text = SimpleDateFormat("MMM dd", locale)
                                                .format(expense.date),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFF757575)
                                        )
                                    }

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "$currencySymbol ${String.format("%.0f", expense.amount)}",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFFC62828)
                                        )

                                        // Add Edit and Delete buttons for expenses
                                        if (onEditExpense != null) {
                                            IconButton(
                                                onClick = { onEditExpense(expense) },
                                                modifier = Modifier.size(32.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Edit,
                                                    contentDescription = "Edit expense",
                                                    tint = Color(0xFFE64A19),
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                        }

                                        if (onDeleteExpense != null) {
                                            IconButton(
                                                onClick = { onDeleteExpense(expense) },
                                                modifier = Modifier.size(32.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Delete,
                                                    contentDescription = "Delete expense",
                                                    tint = Color(0xFFC62828),
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}



/*@Composable
fun AddCategoryDialog(
    type: TransactionType,
    currencySymbol: String,
    initialName: String = "",
    initialAmount: String = "",
    onDismiss: () -> Unit,
    onAdd: (name: String, amount: Double) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var amount by remember { mutableStateOf(initialAmount) }
    var showNameError by remember { mutableStateOf(false) }
    var showAmountError by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    val categories = listOf(
        stringResource(id = R.string.groceries),
        stringResource(id = R.string.rent),
        stringResource(id = R.string.utilities),
        stringResource(id = R.string.transportation),
        stringResource(id = R.string.entertainment),
        stringResource(id = R.string.healthcare),
        stringResource(id = R.string.shopping),
        stringResource(id = R.string.other)
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (type == TransactionType.INCOME)
                    stringResource(id = R.string.add_income)
                else
                    stringResource(id = R.string.add_category)
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                if (type == TransactionType.OUTCOME) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        items(categories) { category ->
                            FilterChip(
                                selected = category == selectedCategory,
                                onClick = {
                                    selectedCategory = category
                                    name = category
                                },
                                label = { Text(category) }
                            )
                        }
                    }
                }

                // Name TextField
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        showNameError = false
                    },
                    label = {
                        Text(
                            text = if (type == TransactionType.INCOME)
                                stringResource(id = R.string.income_name)
                            else
                                stringResource(id = R.string.category_name)
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    singleLine = true,
                    isError = showNameError
                )

                // Name Error Message
                if (showNameError) {
                    Text(
                        text = if (type == TransactionType.INCOME)
                            stringResource(id = R.string.please_enter_income_name)
                        else
                            stringResource(id = R.string.please_enter_category_name),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }

                // Amount TextField
                OutlinedTextField(
                    value = amount,
                    onValueChange = {
                        if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                            amount = it
                            showAmountError = false
                        } else {
                            showAmountError = true
                        }
                    },
                    label = { Text(stringResource(id = R.string.amount)) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    leadingIcon = { Text(currencySymbol) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    isError = showAmountError
                )

                // Amount Error Message
                if (showAmountError) {
                    Text(
                        text = stringResource(id = R.string.please_enter_amount),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    // Reset error states
                    showNameError = name.isBlank()
                    showAmountError = amount.isBlank()

                    val amountValue = amount.toDoubleOrNull()

                    if (name.isNotBlank() && amountValue != null) {
                        onAdd(name, amountValue)
                    }
                }
            ) {
                Text(text = stringResource(
                    if (initialName.isEmpty()) R.string.Add else R.string.Save
                ))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(id = R.string.Cancel))
            }
        }
    )
}*/

@Composable
fun AddCategoryDialog(
    type: TransactionType,
    currencySymbol: String,
    initialName: String = "",
    initialAmount: String = "",
    onDismiss: () -> Unit,
    onAdd: (name: String, amount: Double) -> Unit
) {
    val context = LocalContext.current
    var name by remember { mutableStateOf(initialName) }
    var amount by remember { mutableStateOf(initialAmount) }
    var showNameError by remember { mutableStateOf(false) }
    var showAmountError by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    val categories = listOf(
        BudgetLocalizedStrings.getString("groceries", context),
        BudgetLocalizedStrings.getString("rent", context),
        BudgetLocalizedStrings.getString("utilities", context),
        BudgetLocalizedStrings.getString("transportation", context),
        BudgetLocalizedStrings.getString("entertainment", context),
        BudgetLocalizedStrings.getString("healthcare", context),
        BudgetLocalizedStrings.getString("shopping", context),
        BudgetLocalizedStrings.getString("other", context)
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (type == TransactionType.INCOME)
                    BudgetLocalizedStrings.getString("add_income", context)
                else
                    BudgetLocalizedStrings.getString("add_category", context)
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                if (type == TransactionType.OUTCOME) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        items(categories) { category ->
                            FilterChip(
                                selected = category == selectedCategory,
                                onClick = {
                                    selectedCategory = category
                                    name = category
                                },
                                label = { Text(category) }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        showNameError = false
                    },
                    label = {
                        Text(
                            text = if (type == TransactionType.INCOME)
                                BudgetLocalizedStrings.getString("income_name", context)
                            else
                                BudgetLocalizedStrings.getString("category_name", context)
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    singleLine = true,
                    isError = showNameError
                )

                if (showNameError) {
                    Text(
                        text = if (type == TransactionType.INCOME)
                            BudgetLocalizedStrings.getString("please_enter_income_name", context)
                        else
                            BudgetLocalizedStrings.getString("please_enter_category_name", context),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }

                OutlinedTextField(
                    value = amount,
                    onValueChange = {
                        if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                            amount = it
                            showAmountError = false
                        } else {
                            showAmountError = true
                        }
                    },
                    label = { Text(BudgetLocalizedStrings.getString("amount", context)) },
                    leadingIcon = { Text(currencySymbol) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    singleLine = true,
                    isError = showAmountError
                )

                if (showAmountError) {
                    Text(
                        text = BudgetLocalizedStrings.getString("please_enter_amount", context),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    showNameError = name.isBlank()
                    showAmountError = amount.isBlank()

                    val amountValue = amount.toDoubleOrNull()

                    if (name.isNotBlank() && amountValue != null) {
                        onAdd(name, amountValue)
                    }
                }
            ) {
                Text(
                    text = if (initialName.isEmpty())
                        BudgetLocalizedStrings.getString("add", context)
                    else
                        BudgetLocalizedStrings.getString("save", context)
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(BudgetLocalizedStrings.getString("cancel", context))
            }
        }
    )
}
@Composable
fun AddExpenseToCategory(
    categoryName: String,
    currencySymbol: String,
    initialDescription: String = "", // Add this parameter
    initialAmount: String = "",      // Add this parameter
    onDismiss: () -> Unit,
    onAdd: (name: String, amount: Double) -> Unit
) {
    val context = LocalContext.current
    var name by remember { mutableStateOf(initialDescription) } // Use initialDescription
    var amount by remember { mutableStateOf(initialAmount) }    // Use initialAmount
    var showNameError by remember { mutableStateOf(false) }
    var showAmountError by remember { mutableStateOf(false) }

    val isEditing = initialDescription.isNotEmpty() || initialAmount.isNotEmpty()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (isEditing) {
                    BudgetLocalizedStrings.getString("edit_expense", context)
                } else {
                    BudgetLocalizedStrings.getString("add_expense_to_category", context)
                        .format(categoryName)
                }
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                // Description TextField
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        showNameError = false
                    },
                    label = { Text(BudgetLocalizedStrings.getString("description", context)) },
                    placeholder = {
                        if (!isEditing) {
                            Text(BudgetLocalizedStrings.getString("enter_expense_description", context).format(categoryName))
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    singleLine = true,
                    isError = showNameError
                )

                // Name Error Message
                if (showNameError) {
                    Text(
                        text = BudgetLocalizedStrings.getString("please_enter_description", context),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }

                // Amount TextField
                OutlinedTextField(
                    value = amount,
                    onValueChange = {
                        if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                            amount = it
                            showAmountError = false
                        } else {
                            showAmountError = true
                        }
                    },
                    label = { Text(BudgetLocalizedStrings.getString("amount", context)) },
                    leadingIcon = { Text(currencySymbol) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    singleLine = true,
                    isError = showAmountError
                )

                // Amount Error Message
                if (showAmountError) {
                    Text(
                        text = BudgetLocalizedStrings.getString("please_enter_amount", context),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    // Reset error states
                    showNameError = name.isBlank()
                    showAmountError = amount.isBlank()

                    val amountValue = amount.toDoubleOrNull()

                    if (name.isNotBlank() && amountValue != null) {
                        onAdd(name, amountValue)
                    }
                }
            ) {
                Text(
                    text = if (isEditing) {
                        BudgetLocalizedStrings.getString("save", context)
                    } else {
                        BudgetLocalizedStrings.getString("add", context)
                    }
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(BudgetLocalizedStrings.getString("cancel", context))
            }
        }
    )
}