package com.rabapp.mybudget

import android.app.Application
import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.runBlocking
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Currency
import java.util.Locale
import kotlin.math.roundToInt


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionHistoryScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val transactionManager = remember { TransactionnManager(context) }
    val currentCurrency = rememberCurrency()
   /* val currencySymbol = remember(currentCurrency) {
        SettingActivity.CURRENCY_SYMBOLS[currentCurrency] ?: "$"
    }*/

    val currencySymbol = remember(currentCurrency) {
        // Update this line to use CurrencyManager.CURRENCY_SYMBOLS
        CurrencyManager.getCurrencySymbol(context)
    }
    val viewModel: OutcomeViewModel = viewModel(
        factory = OutcomeViewModelFactory(context.applicationContext as Application)
    )
    val expenses by viewModel.expenses.collectAsState()
    val monthlyTotalExpenses by viewModel.monthlyTotalExpenses.collectAsState()
    val categories by viewModel.categories.collectAsState()

    // Fetch all transactions with error handling
    val (allTransactions, allCategories) = remember {
        try {
            runBlocking {
                Log.d("TransactionHistory", "Fetching transactions")
                transactionManager.getTransactionsAndCategories()
            }
        } catch (e: Exception) {
            Log.e("TransactionHistory", "Error fetching transactions", e)
            Pair(emptyList(), emptyList())
        }
    }


    val availableYears = remember(allTransactions) {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val transactionYears = allTransactions
            .mapNotNull { transaction ->
                val calendar = Calendar.getInstance().apply { time = transaction.date }
                calendar.get(Calendar.YEAR)
            }
            .distinct()
            .sorted()

        // Include a wider range of years
        val extendedYears = ((currentYear - 5)..(currentYear + 5))
            .toList()
            .plus(transactionYears)
            .distinct()
            .sorted()

        Log.d("TransactionHistory", "Available years: $extendedYears")
        extendedYears
    }
    // Use derivedStateOf to ensure proper state management
/*    var selectedYear by remember {
        mutableStateOf(availableYears.lastOrNull() ?: Calendar.getInstance().get(Calendar.YEAR))
    }*/
    // Initialize selected year to current year
    var selectedYear by remember {
        mutableStateOf(Calendar.getInstance().get(Calendar.YEAR))
    }

   // var selectedMonth by remember { mutableStateOf(11) } // December is 11 (0-based index)
    var selectedMonth by remember {
        mutableStateOf(Calendar.getInstance().get(Calendar.MONTH))
    }

    val months = listOf(
        "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    )
    LaunchedEffect(Unit) {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val currentMonth = Calendar.getInstance().get(Calendar.MONTH)

        // Update current month and load expenses
        viewModel.updateCurrentMonth(currentYear, currentMonth)

        // Force load all expenses for current month
        viewModel.loadAllExpenses()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.transaction_history)) }
                ,
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            // Year Selection
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Determine the layout direction
                    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

                    // Left Navigation Button
                    IconButton(
                        onClick = {
                            val currentIndex = availableYears.indexOf(selectedYear)
                            if (currentIndex > 0) {
                                // Move to previous year
                                selectedYear = availableYears[currentIndex - 1]
                            }
                        },
                        enabled = availableYears.indexOf(selectedYear) > 0
                    ) {
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowLeft,
                            contentDescription =("hhhh" ),
                            // Rotate the icon if in RTL layout
                            modifier = Modifier.rotate(if (isRtl) 180f else 0f)
                        )
                    }

                    // Selected Year Text
                    Text(
                        text = selectedYear.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    // Right Navigation Button
                    IconButton(
                        onClick = {
                            val currentIndex = availableYears.indexOf(selectedYear)
                            if (currentIndex < availableYears.size - 1) {
                                // Move to next year
                                selectedYear = availableYears[currentIndex + 1]
                            }
                        },
                        enabled = availableYears.indexOf(selectedYear) < availableYears.size - 1
                    ) {
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowRight,
                            contentDescription = ("yyy"),
                            // Rotate the icon if in RTL layout
                            modifier = Modifier.rotate(if (isRtl) 180f else 0f)
                        )
                    }
                }

            }

            // Month Grid with 2 rows
            LazyVerticalGrid(
                columns = GridCells.Fixed(6), // 6 months per row for 2 rows
                contentPadding = PaddingValues(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                itemsIndexed(months) { index, month ->
                    MonthGridItem(
                        month = month,
                        isSelected = selectedMonth == index,
                        onClick = {
                            selectedMonth = index
                            viewModel.loadExpensesForMonth(selectedYear, index)

                        }
                    )
                }
            }

            // Show transactions for the selected month
            val filteredTransactions = remember(selectedYear, selectedMonth, allTransactions) {
                allTransactions.filter { transaction ->
                    val calendar = Calendar.getInstance().apply { time = transaction.date }
                    calendar.get(Calendar.YEAR) == selectedYear &&
                            calendar.get(Calendar.MONTH) == selectedMonth
                }
            }

            if (filteredTransactions.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(id = R.string.no_transactions_month),
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    // Transactions Header
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth()
                                .padding(horizontal = 16.dp),

                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = stringResource(id = R.string.recent_transaction),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    items(filteredTransactions) { transaction ->
                        TransactionCategoryCard(
                            transaction = transaction,
                            currencySymbol = currencySymbol,
                            monthlyTotalExpenses = expenses.values.flatten().sumOf { it.amount },

                             // Pass monthly total expenses
                        )
                    }

                    items(categories) { category ->
                        LaunchedEffect(category.id) {
                            viewModel.loadExpensesForCategory(category.id)
                        }
                        ExpensesCard(
                            currencySymbol = currencySymbol,
                            expenses = expenses[category.id].orEmpty()
                        )
                    }

                }
            }


        }
    }

}

@Composable
fun TransactionHistoryCard(
    transaction: Transaction,
    currencySymbol: String,
    expenses: List<Expense> = emptyList(),
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Transaction Details
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = transaction.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "$currencySymbol${transaction.amount}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Date
            Text(
                text = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                    .format(transaction.date),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Show related expenses if any
            if (expenses.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Related Expenses",
                    style = MaterialTheme.typography.titleSmall
                )
                expenses.forEach { expense ->
                    ExpenseItem(
                        expense = expense,
                        currencySymbol = currencySymbol
                    )
                }
            }
        }
    }
}

@Composable
private fun ExpenseItem(
    expense: Expense,
    currencySymbol: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = expense.description,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = "$currencySymbol${expense.amount}",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun MonthGridItem(
    month: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(4.dp)
            .height(40.dp)
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.surfaceVariant,
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) 4.dp else 0.dp
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = month,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected)
                    MaterialTheme.colorScheme.onPrimary
                else
                    MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


@Composable
fun TransactionCategoryCard(
    transaction: Transaction,
    currencySymbol: String,
    monthlyTotalExpenses: Double,
    modifier: Modifier = Modifier
) {
    // Log the monthly total expenses for debugging
    Log.d("TransactionCategoryCard", "Monthly Total Expenses: $monthlyTotalExpenses")

    // Define color and icon based on transaction type
    val (backgroundColor, textColor, iconColor) = when (transaction.type) {
        TransactionType.INCOME -> Triple(
            Color(0xFFE3F2FD),  // Light blue background
            Color(0xFF1976D2),  // Dark blue text
            Color(0xFF2196F3)   // Bright blue for amount
        )
        TransactionType.OUTCOME -> Triple(
            Color(0xFFFBE9E7),  // Light red/orange background
            Color(0xFFE64A19),  // Dark red/orange text
            Color(0xFFFF5722)   // Bright red/orange for amount
        )
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left side - Transaction details
            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.weight(1f)
            ) {
                // Transaction Name
                Text(
                    text = transaction.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = textColor
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Transaction Amount with type indicator
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(modifier = Modifier.width(8.dp))

                    // Amount Text
                    Text(
                        text = "$currencySymbol ${String.format("%.0f", transaction.amount)}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = iconColor
                    )

                    // Percentage of monthly total and Monthly Total
                    if (monthlyTotalExpenses > 0.0 && transaction.type == TransactionType.OUTCOME) {
                        Spacer(modifier = Modifier.width(8.dp))

                        // Percentage calculation
                        val percentage = try {
                            (transaction.amount / monthlyTotalExpenses * 100).roundToInt()
                        } catch (e: Exception) {
                            Log.e("TransactionCategoryCard", "Error calculating percentage", e)
                            0
                        }

                        Text(
                            text = "($percentage%)",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )

                        // Monthly Total Display
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "/ $currencySymbol ${String.format("%.0f", monthlyTotalExpenses)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }
                }
            }

            // Right side - Transaction Date
            Text(
                text = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(transaction.date),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
    }
}