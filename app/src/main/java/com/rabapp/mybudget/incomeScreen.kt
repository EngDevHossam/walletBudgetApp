package com.rabapp.mybudget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.IconButton
import java.util.Currency
import java.util.Date
import java.util.UUID
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.compose.ui.platform.LocalContext
import android.app.Application
import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.zIndex
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow



/*@Composable
fun IncomeScreen() {
    val context = LocalContext.current
    val isArabic = LocaleUtils.isArabic(context)
    val layoutDirection = if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        val viewModel: IncomeViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
            factory = IncomeViewModelFactory(context.applicationContext as Application)
        )


        val incomeTransactions by viewModel.incomeTransactions.collectAsState()

        var showAddDialog by remember { mutableStateOf(false) }
        var showEditDialog by remember { mutableStateOf(false) }
        var selectedTransaction by remember { mutableStateOf<Transaction?>(null) }
        var showDeleteConfirmationDialog by remember { mutableStateOf(false) }
        var transactionToDelete by remember { mutableStateOf<Transaction?>(null) }

        val currentCurrency = rememberCurrency()
       *//*val currencySymbol = remember(currentCurrency) {
            SettingActivity.CURRENCY_SYMBOLS[currentCurrency] ?: "$"
        }*//*
        val currencySymbol = remember(currentCurrency) {
            // Update this line to use CurrencyManager.CURRENCY_SYMBOLS
            CurrencyManager.getCurrencySymbol(context)
        }

        val scrollState = rememberLazyListState()

        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                state = scrollState,
                contentPadding = PaddingValues(bottom = 80.dp), // Increased bottom padding
                modifier = Modifier.fillMaxSize()
                *//*modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 50.dp)*//*  // Reduced padding for banner ad
            ) {
                // Month and Summary Item
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = SimpleDateFormat("MMMM", Locale.getDefault())
                                    .format(Date())
                                    .uppercase(),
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
                if (incomeTransactions.isEmpty()) {
                   *//* item {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = stringResource(id = R.string.no_transaction_yet),
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.Gray
                            )
                            Text(
                                text = stringResource(id = R.string.click_to_add_transaction),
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
                                    text = stringResource(id = R.string.no_transaction_yet),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.Gray
                                )
                                Text(
                                    text = stringResource(id = R.string.click_to_add_transaction),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }

                // Income Transactions
                items(incomeTransactions) { transaction ->
                   *//* TransactionCard(
                        transaction = transaction,
                        currencySymbol = currencySymbol,
                        onEdit = {
                            selectedTransaction = it
                            showEditDialog = true
                        },
                        onDelete = { transactionToDelete ->
                            viewModel.deleteTransaction(transactionToDelete)
                        }
                    )*//*

                    TransactionCard(
                        transaction = transaction,
                        currencySymbol = currencySymbol,
                        onEdit = {
                            selectedTransaction = it
                            showEditDialog = true
                        },
                        onDelete = { transaction ->
                            showDeleteConfirmationDialog = true
                            transactionToDelete = transaction
                        }
                    )
                }
            }

            // Floating Action Button
            *//*FloatingActionButton(
                onClick = { showAddDialog = true },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 16.dp, bottom = 16.dp)  // Adjusted for banner ad
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Income"
                )
            }*//*

            Box(
                modifier = Modifier
                    .matchParentSize()
                    .zIndex(1f)
            ) {
                FloatingActionButton(
                    onClick = {
                        Log.d("OutcomeScreen", "FAB clicked")
                        showAddDialog = true
                    },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 16.dp, bottom = 66.dp)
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

            // Add Income Dialog
            if (showAddDialog) {
                AddIncomeDialog(
                    currencySymbol = currencySymbol,
                    onDismiss = { showAddDialog = false },
                    onAdd = { newTransaction ->
                        viewModel.addTransaction(newTransaction)
                        showAddDialog = false
                    }
                )
            }

            // Edit Dialog
            if (showEditDialog && selectedTransaction != null) {
                AddIncomeDialog(
                    currencySymbol = currencySymbol,
                    initialName = selectedTransaction?.name ?: "",
                    initialAmount = selectedTransaction?.amount?.toString() ?: "",
                    onDismiss = {
                        showEditDialog = false
                        selectedTransaction = null
                    },
                    onAdd = { editedTransaction ->
                        val updatedTransaction = editedTransaction.copy(
                            id = selectedTransaction?.id ?: UUID.randomUUID().toString()
                        )
                        viewModel.updateTransaction(updatedTransaction)
                        showEditDialog = false
                        selectedTransaction = null
                    }
                )
            }

            if (showDeleteConfirmationDialog && transactionToDelete != null) {
                AlertDialog(
                    onDismissRequest = {
                        showDeleteConfirmationDialog = false
                        transactionToDelete = null
                    },
                    title = {
                        Text(
                            text = stringResource(id = R.string.confirm_delete_transaction_title),
                            style = MaterialTheme.typography.titleMedium
                        )
                    },
                    text = {
                        Text(
                            text = stringResource(
                                id = R.string.confirm_delete_transaction_message,
                                transactionToDelete?.name ?: ""
                            ),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                transactionToDelete?.let { transaction ->
                                    viewModel.deleteTransaction(transaction)
                                }
                                showDeleteConfirmationDialog = false
                                transactionToDelete = null
                            }
                        ) {
                            Text(stringResource(id = R.string.Delete))
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                showDeleteConfirmationDialog = false
                                transactionToDelete = null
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
fun IncomeScreen() {
    val context = LocalContext.current
    val currentLanguage = LocaleUtils.getCurrentLanguage(context)
    val isArabic = currentLanguage == "ar"
    val layoutDirection = if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        val viewModel: IncomeViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
            factory = IncomeViewModelFactory(context.applicationContext as Application)
        )

        val incomeTransactions by viewModel.incomeTransactions.collectAsState()

        var showAddDialog by remember { mutableStateOf(false) }
        var showEditDialog by remember { mutableStateOf(false) }
        var selectedTransaction by remember { mutableStateOf<Transaction?>(null) }
        var showDeleteConfirmationDialog by remember { mutableStateOf(false) }
        var transactionToDelete by remember { mutableStateOf<Transaction?>(null) }

        val currentCurrency = rememberCurrency()
        val currencySymbol = remember(currentCurrency) {
            CurrencyManager.getCurrencySymbol(context)
        }

        val scrollState = rememberLazyListState()

        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                state = scrollState,
                contentPadding = PaddingValues(bottom = 80.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                // Month and Summary Item
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            val locale = if (isArabic) Locale("ar") else Locale.getDefault()
                            Text(
                                text = SimpleDateFormat("MMMM", locale)
                                    .format(Date())
                                    .uppercase(),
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
                if (incomeTransactions.isEmpty()) {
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
                                    text = BudgetLocalizedStrings.getString("no_transaction_yet", context),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.Gray
                                )
                                Text(
                                    text = BudgetLocalizedStrings.getString("click_to_add_transaction", context),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }

                // Income Transactions
                items(incomeTransactions) { transaction ->
                    TransactionCard(
                        transaction = transaction,
                        currencySymbol = currencySymbol,
                        context = context,
                        onEdit = {
                            selectedTransaction = it
                            showEditDialog = true
                        },
                        onDelete = { transaction ->
                            showDeleteConfirmationDialog = true
                            transactionToDelete = transaction
                        }
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 80.dp) // Account for bottom navigation bar
            ) {
                FloatingActionButton(
                    onClick = {
                        Log.d("IncomeScreen", "FAB clicked")
                        showAddDialog = true
                    },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Income"
                    )
                }
            }

            // Banner Ad at Bottom
          /*  BannerAdView(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
            )*/

            // Add Income Dialog
            if (showAddDialog) {
                AddIncomeDialog(
                    currencySymbol = currencySymbol,
                    context = context,
                    onDismiss = { showAddDialog = false },
                    onAdd = { newTransaction ->
                        viewModel.addTransaction(newTransaction)
                        showAddDialog = false
                    }
                )
            }

            // Edit Dialog
            if (showEditDialog && selectedTransaction != null) {
                AddIncomeDialog(
                    currencySymbol = currencySymbol,
                    context = context,
                    initialName = selectedTransaction?.name ?: "",
                    initialAmount = selectedTransaction?.amount?.toString() ?: "",
                    onDismiss = {
                        showEditDialog = false
                        selectedTransaction = null
                    },
                    onAdd = { editedTransaction ->
                        val updatedTransaction = editedTransaction.copy(
                            id = selectedTransaction?.id ?: UUID.randomUUID().toString()
                        )
                        viewModel.updateTransaction(updatedTransaction)
                        showEditDialog = false
                        selectedTransaction = null
                    }
                )
            }

            if (showDeleteConfirmationDialog && transactionToDelete != null) {
                AlertDialog(
                    onDismissRequest = {
                        showDeleteConfirmationDialog = false
                        transactionToDelete = null
                    },
                    title = {
                        Text(
                            text = BudgetLocalizedStrings.getString("confirm_delete_transaction_title", context),
                            style = MaterialTheme.typography.titleMedium
                        )
                    },
                    text = {
                        Text(
                            text = BudgetLocalizedStrings.getString("confirm_delete_transaction_message", context)
                                .format(transactionToDelete?.name ?: ""),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                transactionToDelete?.let { transaction ->
                                    viewModel.deleteTransaction(transaction)
                                }
                                showDeleteConfirmationDialog = false
                                transactionToDelete = null
                            }
                        ) {
                            Text(BudgetLocalizedStrings.getString("delete", context))
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                showDeleteConfirmationDialog = false
                                transactionToDelete = null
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
fun AddIncomeDialog(
    currencySymbol: String,  // Add this parameter

    initialName: String = "",
    initialAmount: String = "",
    onDismiss: () -> Unit,
    onAdd: (Transaction) -> Unit
) {
    var incomeName by remember { mutableStateOf(initialName) }
    var incomeAmount by remember { mutableStateOf(initialAmount) }
    var showError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialName.isEmpty()) stringResource(id = R.string.add_income)
        else stringResource(id = R.string.edit_income)) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                OutlinedTextField(
                    value = incomeName,
                    onValueChange = { incomeName = it },
                    label = { Text(stringResource(id = R.string.income_name)) },
                   // keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),


                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    singleLine = true
                )

                OutlinedTextField(
                    value = incomeAmount,
                    onValueChange = {
                        if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                            incomeAmount = it
                            showError = false
                        } else {
                            showError = true
                        }
                    },
                    label = { Text(stringResource(id = R.string.amount)) },
                    leadingIcon = { Text(currencySymbol) },

                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    singleLine = true,
                    isError = showError
                )

                if (showError) {
                    Text(
                        text = stringResource(id = R.string.error),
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
                    val amount = incomeAmount.toDoubleOrNull()
                    if (incomeName.isNotBlank() && amount != null) {
                        val transaction = Transaction(
                            id = UUID.randomUUID().toString(),
                            name = incomeName,
                            amount = amount,
                            type = TransactionType.INCOME,
                            date = Date()
                        )
                        onAdd(transaction)
                    } else {
                        showError = true
                    }
                }
            ) {
                Text(if (initialName.isEmpty())  stringResource(id = R.string.Add)
                else stringResource(id = R.string.Save)
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(id = R.string.Cancel))
            }
        }
    )
}*/

/*@Composable
fun AddIncomeDialog(
    currencySymbol: String,
    initialName: String = "",
    initialAmount: String = "",
    onDismiss: () -> Unit,
    onAdd: (Transaction) -> Unit
) {
    var incomeName by remember { mutableStateOf(initialName) }
    var incomeAmount by remember { mutableStateOf(initialAmount) }
    var showNameError by remember { mutableStateOf(false) }
    var showAmountError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                if (initialName.isEmpty())
                    stringResource(id = R.string.add_income)
                else
                    stringResource(id = R.string.edit_income)
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                // Income Name TextField
                OutlinedTextField(
                    value = incomeName,
                    onValueChange = {
                        incomeName = it
                        showNameError = false
                    },
                    label = { Text(stringResource(id = R.string.income_name)) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    singleLine = true,
                    isError = showNameError
                )

                if (showNameError) {
                    Text(
                        text = stringResource(id = R.string.please_enter_income_name),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }

                // Amount TextField
                OutlinedTextField(
                    value = incomeAmount,
                    onValueChange = {
                        if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                            incomeAmount = it
                            showAmountError = false
                        } else {
                            showAmountError = true
                        }
                    },
                    label = { Text(stringResource(id = R.string.amount)) },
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
                    showNameError = incomeName.isBlank()
                    showAmountError = incomeAmount.isBlank()

                    // Validate inputs
                    val amount = incomeAmount.toDoubleOrNull()

                    if (incomeName.isNotBlank() && amount != null) {
                        val transaction = Transaction(
                            id = UUID.randomUUID().toString(),
                            name = incomeName,
                            amount = amount,
                            type = TransactionType.INCOME,
                            date = Date()
                        )
                        onAdd(transaction)
                    }
                }
            ) {
                Text(
                    if (initialName.isEmpty())
                        stringResource(id = R.string.Add)
                    else
                        stringResource(id = R.string.Save)
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(id = R.string.Cancel))
            }
        }
    )
}*/

@Composable
fun AddIncomeDialog(
    currencySymbol: String,
    context: Context,
    initialName: String = "",
    initialAmount: String = "",
    onDismiss: () -> Unit,
    onAdd: (Transaction) -> Unit
) {
    var incomeName by remember { mutableStateOf(initialName) }
    var incomeAmount by remember { mutableStateOf(initialAmount) }
    var showNameError by remember { mutableStateOf(false) }
    var showAmountError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                if (initialName.isEmpty())
                    BudgetLocalizedStrings.getString("add_income", context)
                else
                    BudgetLocalizedStrings.getString("edit_income", context)
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                // Income Name TextField
                OutlinedTextField(
                    value = incomeName,
                    onValueChange = {
                        incomeName = it
                        showNameError = false
                    },
                    label = { Text(BudgetLocalizedStrings.getString("income_name", context)) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    singleLine = true,
                    isError = showNameError
                )

                if (showNameError) {
                    Text(
                        text = BudgetLocalizedStrings.getString("please_enter_income_name", context),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }

                // Amount TextField
                OutlinedTextField(
                    value = incomeAmount,
                    onValueChange = {
                        if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                            incomeAmount = it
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
                    // Reset error states
                    showNameError = incomeName.isBlank()
                    showAmountError = incomeAmount.isBlank()

                    // Validate inputs
                    val amount = incomeAmount.toDoubleOrNull()

                    if (incomeName.isNotBlank() && amount != null) {
                        val transaction = Transaction(
                            id = UUID.randomUUID().toString(),
                            name = incomeName,
                            amount = amount,
                            type = TransactionType.INCOME,
                            date = Date()
                        )
                        onAdd(transaction)
                    }
                }
            ) {
                Text(
                    if (initialName.isEmpty())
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
fun TransactionCard(
    transaction: Transaction,
    currencySymbol: String,
    context: Context,
    onEdit: (Transaction) -> Unit,
    onDelete: (Transaction) -> Unit
) {
    val isArabic = BudgetLocalizedStrings.isRTL(context)
    val locale = if (isArabic) Locale("ar") else Locale.getDefault()
    val dateFormat = remember { SimpleDateFormat("MMM dd, yyyy", locale) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF63C98C)
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = transaction.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = if (isArabic) TextAlign.Right else TextAlign.Left,
                    color = Color.White
                )
                Text(
                    text = dateFormat.format(transaction.date),
                    textAlign = if (isArabic) TextAlign.Right else TextAlign.Left,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }

            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "$currencySymbol ${String.format("%.0f", transaction.amount)}",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (transaction.type == TransactionType.INCOME) Color.White else Color(0xFFFFCDD2),
                    fontWeight = FontWeight.Bold,
                    textAlign = if (isArabic) TextAlign.Right else TextAlign.Left,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = { onEdit(transaction) }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = BudgetLocalizedStrings.getString("edit", context),
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    IconButton(
                        onClick = { onDelete(transaction) }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = BudgetLocalizedStrings.getString("delete", context),
                            tint = Color(0xFFFFCDD2),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

