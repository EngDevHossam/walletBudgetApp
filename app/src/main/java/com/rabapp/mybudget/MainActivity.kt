package com.rabapp.mybudget

import android.app.Activity
import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Settings
import android.Manifest
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.clickable
import androidx.compose.runtime.remember
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider

import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rabapp.mybudget.ui.theme.MyBudgetTheme
import java.text.SimpleDateFormat
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.res.painterResource
import java.util.Calendar
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.google.android.gms.ads.AdView
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.util.Currency
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt
class MainActivity : ComponentActivity() {

  //  private lateinit var appOpenAdManager: AppOpenAdManager
 //   private var bannerAdView: AdView? = null
   // private lateinit var subscriptionManager: SubscriptionManager


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Initialize App Open Ad Manager
/* val app = application as YourApplication
        appOpenAdManager = AppOpenAdManager(
            application = application,
            premiumManager = app.getSubscriptionManager() // Assuming SubscriptionManager implements PremiumManager
        )*/


        val outcomeViewModel: OutcomeViewModel by viewModels {
            OutcomeViewModelFactory(application)
        }

        setContent {
            MyBudgetTheme {

                //  BudgetApp()
                val initialTab = intent.getIntExtra("selected_tab", 0)
                val lifecycleOwner = LocalLifecycleOwner.current
                // Handle lifecycle events
                DisposableEffect(lifecycleOwner) {
                    val observer = LifecycleEventObserver { _, event ->
                        when (event) {
                            Lifecycle.Event.ON_CREATE -> {
                                outcomeViewModel.loadMonthlyExpenses()
                            }
                            Lifecycle.Event.ON_RESUME -> {
                                // outcomeViewModel.refreshAllData()
                                //    outcomeViewModel.forceRefreshMonthlyExpenses()
                            }
                            else -> {}
                        }
                    }

                    lifecycleOwner.lifecycle.addObserver(observer)
                    onDispose {
                        lifecycleOwner.lifecycle.removeObserver(observer)
                    }
                }

                // Handle force refresh from settings
                val forceRefresh = intent.getBooleanExtra("FORCE_REFRESH", false)
                LaunchedEffect(forceRefresh) {
                    if (forceRefresh) {
                        //   outcomeViewModel.refreshAllData()
                        //   outcomeViewModel.forceRefreshMonthlyExpenses()
                    }
                }

                BudgetApp(initialSelectedTab = initialTab)
            }
        }
    }
}


@Composable
fun BudgetApp(
    initialSelectedTab: Int = 0
) {
    val context = LocalContext.current
    var selectedTab by remember { mutableStateOf(initialSelectedTab) }
    var showTransactionHistory by remember { mutableStateOf(false) }
    var showCurrencyDialog by remember { mutableStateOf(false) }
    val app = context.applicationContext as YourApplication
    val isPremium = remember { app.getSubscriptionManager().isPremiumUser() }

    if (showTransactionHistory) {
        TransactionHistoryScreen(
            onBack = { showTransactionHistory = false }
        )
    } else {
        Scaffold(
            bottomBar = {
                NavigationBar(
                    containerColor = Color.White
                ) {
                    NavigationBarItem(
                        icon = {
                            Icon(
                                Icons.Default.Home,
                                contentDescription = "Home",
                                tint = if (selectedTab == 0) Color(0xFF4CAF50) else Color(0xFF757575),
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        label = {
                            Text(
                                "Home",
                                color = if (selectedTab == 0) Color(0xFF4CAF50) else Color(0xFF757575)
                            )
                        },
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF4CAF50),
                            selectedTextColor = Color(0xFF4CAF50),
                            indicatorColor = Color.Transparent
                        )
                    )
                    NavigationBarItem(
                        icon = {
                            Icon(
                                painter = painterResource(id = R.drawable.imgincome),
                                contentDescription = "Income",
                                tint = Color.Unspecified, // This preserves the original colors
                                modifier = Modifier.size(24.dp)

                            )
                        },
                        label = {
                            Text(
                                "Income",
                                color = if (selectedTab == 1) Color(0xFF4CAF50) else Color(0xFF757575)
                            )
                        },
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF4CAF50),
                            selectedTextColor = Color(0xFF4CAF50),
                            indicatorColor = Color.Transparent
                        )
                    )
                    NavigationBarItem(
                        icon = {
                            Icon(
                                painter = painterResource(id = R.drawable.imgoutcome),
                                contentDescription = "Income",
                                tint = Color.Unspecified, // This preserves the original colors
                                modifier = Modifier.size(24.dp)

                            )
                        },
                        label = {
                            Text(
                                "Outcome",
                                color = if (selectedTab == 2) Color(0xFF4CAF50) else Color(0xFF757575)
                            )
                        },
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF4CAF50),
                            selectedTextColor = Color(0xFF4CAF50),
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        ) { paddingValues ->
            when (selectedTab) {
                0 -> HomeScreenContent(
                    modifier = Modifier.padding(paddingValues),
                    onShowTransactionHistory = { showTransactionHistory = true },
                    onShowCurrencyDialog = { showCurrencyDialog = true }
                )
                1 -> IncomeScreen()
                2 -> OutcomeScreen()
            }
        }

        if (showCurrencyDialog) {
            CurrencySelectionDialog(
                onDismissRequest = { showCurrencyDialog = false },
                onCurrencySelected = { currency ->
                    // Handle currency selection
                    showCurrencyDialog = false
                }
            )
        }
    }
}


/*@Composable
fun BudgetApp(
    initialSelectedTab: Int = 0
) {
    val context = LocalContext.current
    var selectedTab by remember { mutableStateOf(initialSelectedTab) }
    var showTransactionHistory by remember { mutableStateOf(false) }
    var showCurrencyDialog by remember { mutableStateOf(false) }
    val app = context.applicationContext as YourApplication
    val isPremium = remember { app.getSubscriptionManager().isPremiumUser() }

    if (showTransactionHistory) {
        TransactionHistoryScreen(
            onBack = { showTransactionHistory = false }
        )
    } else {
        Scaffold(
            bottomBar = {
                Column {
                    // Navigation bar always on top
                    NavigationBar(containerColor = Color.White) {
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    Icons.Default.Home,
                                    contentDescription = "Home",
                                    tint = if (selectedTab == 0) Color(0xFF4CAF50) else Color(0xFF757575),
                                    modifier = Modifier.size(24.dp)
                                )
                            },
                            label = {
                                Text(
                                    "Home",
                                    color = if (selectedTab == 0) Color(0xFF4CAF50) else Color(0xFF757575)
                                )
                            },
                            selected = selectedTab == 0,
                            onClick = { selectedTab = 0 },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color(0xFF4CAF50),
                                selectedTextColor = Color(0xFF4CAF50),
                                indicatorColor = Color.Transparent
                            )
                        )

                        NavigationBarItem(
                            icon = {
                                Icon(
                                    painter = painterResource(id = R.drawable.imgincome),
                                    contentDescription = "Income",
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(24.dp)
                                )
                            },
                            label = {
                                Text(
                                    "Income",
                                    color = if (selectedTab == 1) Color(0xFF4CAF50) else Color(0xFF757575)
                                )
                            },
                            selected = selectedTab == 1,
                            onClick = { selectedTab = 1 },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color(0xFF4CAF50),
                                selectedTextColor = Color(0xFF4CAF50),
                                indicatorColor = Color.Transparent
                            )
                        )

                        NavigationBarItem(
                            icon = {
                                Icon(
                                    painter = painterResource(id = R.drawable.imgoutcome),
                                    contentDescription = "Outcome",
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(24.dp)
                                )
                            },
                            label = {
                                Text(
                                    "Outcome",
                                    color = if (selectedTab == 2) Color(0xFF4CAF50) else Color(0xFF757575)
                                )
                            },
                            selected = selectedTab == 2,
                            onClick = { selectedTab = 2 },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color(0xFF4CAF50),
                                selectedTextColor = Color(0xFF4CAF50),
                                indicatorColor = Color.Transparent
                            )
                        )
                    }

                    // Banner ad pinned BELOW nav bar
                    if (!isPremium) {
                        BannerAdView(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        )
                    }
                }
            }
        ) { paddingValues ->

            // Apply padding from Scaffold
            Box(modifier = Modifier.padding(paddingValues)) {
                when (selectedTab) {
                    0 -> HomeScreenContent(
                        modifier = Modifier.fillMaxSize(),
                        onShowTransactionHistory = { showTransactionHistory = true },
                        onShowCurrencyDialog = { showCurrencyDialog = true }
                    )
                    1 -> IncomeScreen()
                    2 -> OutcomeScreen()
                }
            }

            if (showCurrencyDialog) {
                CurrencySelectionDialog(
                    onDismissRequest = { showCurrencyDialog = false },
                    onCurrencySelected = { showCurrencyDialog = false }
                )
            }
        }
    }
}*/


@Composable
fun SummaryCard(
    modifier: Modifier = Modifier,
    title: String,
    amount: String,
    currency: String,
    backgroundColor: Color
) {
    Card(
        modifier = modifier
            .height(120.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                color = Color.White,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "$currency $amount",
                color = Color.White,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}



@Composable
fun TransactionCategoryCard(
    transaction: Transaction,
    currencySymbol: String, // Add this parameter

    modifier: Modifier = Modifier
) {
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
                    // Transaction Type Icon
                     Icon(
                         imageVector = when (transaction.type) {
                             TransactionType.INCOME -> Icons.Default.Add
                             TransactionType.OUTCOME -> Icons.Default.Delete
                         },
                         contentDescription = transaction.type.name,
                         tint = iconColor,
                         modifier = Modifier.size(20.dp)
                     )

                    Spacer(modifier = Modifier.width(8.dp))

                    // Amount Text
                    Text(
                        text = "$currencySymbol ${String.format("%.0f", transaction.amount)}",

                        style = MaterialTheme.typography.bodyLarge,
                        color = iconColor
                    )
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


@Composable
fun HomeScreenContent(
    modifier: Modifier = Modifier,
    onShowTransactionHistory: () -> Unit,
    onShowCurrencyDialog: () -> Unit,
    showBannerAd: Boolean = false // Add this parameter
) {
    var forceUpdate by remember { mutableStateOf(0) }
    val context = LocalContext.current
    val currentDate = Date()
    var showSubscriptionScreen by remember { mutableStateOf(false) }

    // ViewModels
    val incomeViewModel: IncomeViewModel = viewModel()
    val outcomeViewModel: OutcomeViewModel = viewModel(
        factory = OutcomeViewModelFactory(context.applicationContext as Application)
    )

    // State from ViewModels
    val totalIncome by incomeViewModel.totalIncome.collectAsState()
    val incomeTransactions by incomeViewModel.incomeTransactions.collectAsState()
    val expenses by outcomeViewModel.expenses.collectAsState()
    val categories by outcomeViewModel.categories.collectAsState()

    // Currency
    val currencySymbol = remember(forceUpdate) {
        CurrencyManager.getCurrencySymbol(context)
    }

    // Calculate current month expenses
    val currentMonthExpenses = remember(expenses) {
        val calendar = Calendar.getInstance()
        val currentYear = calendar.get(Calendar.YEAR)
        val currentMonth = calendar.get(Calendar.MONTH)

        expenses.values.flatten().filter { expense ->
            val expenseCalendar = Calendar.getInstance().apply {
                time = expense.date
            }
            expenseCalendar.get(Calendar.YEAR) == currentYear &&
                    expenseCalendar.get(Calendar.MONTH) == currentMonth
        }
    }

    val totalOutcome = currentMonthExpenses.sumOf { it.amount }

    // Settings launcher
    val settingsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            forceUpdate++
        }
    }

    // Lifecycle handling
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> {
                    outcomeViewModel.loadAllExpenses()
                }
                else -> {}
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    LaunchedEffect(Unit) {
        outcomeViewModel.loadAllExpenses()
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Main scrollable content
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color(0xFFF5F5F5))
        ) {
            // Header Section
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Upgrade Button
                    Button(
                        onClick = { PremiumSubscriptionActivity.start(context) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFFC107)
                        ),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Star",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Upgrade",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Settings and History Icons
                    Row {
                        // Settings Card - Fixed with explicit indication
                        Card(
                            modifier = Modifier
                                .size(56.dp)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = LocalIndication.current,
                                    onClick = {
                                        settingsLauncher.launch(
                                            Intent(context, SettingActivity::class.java)
                                        )
                                    }
                                ),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFE0E0E0)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = "Settings",
                                    tint = Color(0xFF2196F3),
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        // History Card - Fixed with explicit indication
                        Card(
                            modifier = Modifier
                                .size(56.dp)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = LocalIndication.current,
                                    onClick = {
                                        val intent = Intent(context, HistoryActivity::class.java)
                                        context.startActivity(intent)
                                    }
                                ),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFE0E0E0)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.history),
                                    contentDescription = "History",
                                    tint = Color(0xFF2196F3),
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }                }
            }
            // Summary Cards Section
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Total Income Card
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        title = "Total Income",
                        amount = String.format("%.0f", totalIncome),
                        currency = currencySymbol,
                        backgroundColor = Color(0xFF4CAF50)
                    )

                    // Date Column
                    Column(
                        modifier = Modifier.padding(horizontal = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = SimpleDateFormat(
                                "MMMM",
                                Locale.getDefault()
                            ).format(currentDate),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            text = SimpleDateFormat(
                                "yyyy",
                                Locale.getDefault()
                            ).format(currentDate),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray
                        )
                    }

                    // Total Outcome Card
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        title = "Total Outcome",
                        amount = String.format("%.0f", totalOutcome),
                        currency = currencySymbol,
                        backgroundColor = Color(0xFFE57373)
                    )
                }
            }

            // Currency Change Link
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Change Currency (SAR)",
                        color = Color(0xFF2196F3),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            textDecoration = TextDecoration.Underline
                        ),
                        modifier = Modifier.clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        ) { onShowCurrencyDialog() }
                    )
                }
            }

            // Budget Chart
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    contentAlignment = Alignment.Center
                ) {
                    TransactionChart(
                        totalIncome = totalIncome.toFloat(),
                        totalOutcome = totalOutcome.toFloat()
                    )
                }
            }

            // Recent Transactions Header
            item {
                Text(
                    text = "Recent Transactions",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    textAlign = TextAlign.Center
                )
            }

            // Income Transactions
            items(incomeTransactions) { transaction ->
                TransactionCategoryCard(
                    transaction = transaction,
                    currencySymbol = currencySymbol
                )
            }

            // Categories Header (if there are income transactions)
            if (incomeTransactions.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Categories",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Categories with Expenses
            items(categories) { category ->
                LaunchedEffect(category.id) {
                    outcomeViewModel.loadExpensesForCategory(category.id)
                }
                ExpensesCard(
                    currencySymbol = currencySymbol,
                    expenses = expenses[category.id].orEmpty()
                )
            }

            // Bottom spacing
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        // Banner ad at the bottom if requested

   /*if (showBannerAd) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                color = Color.White,
                shadowElevation = 4.dp
            ) {
                BannerAdView(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .padding(5.dp)
                )
            }
        }*/


    }
}



@Composable
fun TransactionChart(
    totalIncome: Float,
    totalOutcome: Float,
    modifier: Modifier = Modifier
) {
    val incomeAnimation = remember { Animatable(0f) }
    val outcomeAnimation = remember { Animatable(0f) }

    LaunchedEffect(totalIncome, totalOutcome) {
        incomeAnimation.animateTo(1f, animationSpec = tween(1000))
        outcomeAnimation.animateTo(1f, animationSpec = tween(1000))
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(250.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .size(200.dp)
                .padding(16.dp)
        ) {
            val strokeWidth = 20.dp.toPx()
            val radius = (size.width - strokeWidth) / 2
            val total = totalIncome + totalOutcome

            // Background circle (always show this)
            drawCircle(
                color = Color(0xFFE0E0E0),
                radius = radius,
                style = Stroke(width = strokeWidth)
            )

            // Only draw arcs if there's data
            if (total > 0) {
                // Outcome arc (red) - starts from top
                val outcomeAngle = (360f * (totalOutcome / total))
                drawArc(
                    color = Color(0xFFE57373),
                    startAngle = -90f,
                    sweepAngle = outcomeAngle * outcomeAnimation.value,
                    useCenter = false,
                    topLeft = Offset(strokeWidth / 2, strokeWidth / 2),
                    size = Size(size.width - strokeWidth, size.height - strokeWidth),
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
                )

                // Income arc (green) - continues after outcome
                val incomeAngle = (360f * (totalIncome / total))
                drawArc(
                    color = Color(0xFF4CAF50),
                    startAngle = -90f + outcomeAngle * outcomeAnimation.value,
                    sweepAngle = incomeAngle * incomeAnimation.value,
                    useCenter = false,
                    topLeft = Offset(strokeWidth / 2, strokeWidth / 2),
                    size = Size(size.width - strokeWidth, size.height - strokeWidth),
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
                )
            }
        }

        // Budget label at bottom
        Text(
            text = "Budget",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}

@Composable
private fun isSystemInLayoutDirectionRtl(): Boolean {
    val configuration = LocalConfiguration.current
    val layoutDirection = configuration.layoutDirection
    return layoutDirection == View.LAYOUT_DIRECTION_RTL
}


@SuppressLint("NewApi", "LocalContextConfigurationRead")
@Composable
fun CurrencySelectionDialog(
    onDismissRequest: () -> Unit,
    onCurrencySelected: (String) -> Unit
) {
    val context = LocalContext.current
    val activity = context as? Activity
    val isArabic = context.resources.configuration.locales[0].language == "ar"

    // Safely get currencies and names with validation
    val (currencies, names) = remember {
        CurrencyManager.getCurrencyNamesAndSymbols(context).let { (curr, nam) ->
            // Filter out any empty entries
            curr.zip(nam).filter { (currency, name) ->
                currency.isNotBlank() && name.isNotBlank()
            }.unzip()
        }
    }

    // Log the data for debugging
    LaunchedEffect(Unit) {
        Log.d("CurrencyDialog", "Currencies: $currencies")
        Log.d("CurrencyDialog", "Names: $names")
    }

    // Ensure current currency is valid
    val currentCurrency = CurrencyManager.getStoredCurrency(context)
    var selectedCurrencyIndex by remember {
        mutableStateOf(currencies.indexOf(currentCurrency).coerceIn(0, currencies.lastIndex))
    }

    if (currencies.isEmpty() || names.isEmpty()) {
        // Show error dialog if no currencies available
        AlertDialog(
            onDismissRequest = onDismissRequest,
            title = {
                Text(
                    text = if (isArabic) "خطأ" else "Error",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Text(
                    text = if (isArabic)
                        "عذراً، لا تتوفر عملات للاختيار منها"
                    else
                        "Sorry, no currencies available for selection"
                )
            },
            confirmButton = {
                TextButton(onClick = onDismissRequest) {
                    Text(if (isArabic) "حسناً" else "OK")
                }
            }
        )
    } else {
        AlertDialog(
            onDismissRequest = onDismissRequest,
            title = {
                Text(
                    text = if (isArabic) "اختر العملة" else "Select Currency",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                LazyColumn(
                    modifier = Modifier
                        .selectableGroup()
                        .fillMaxWidth()
                        .heightIn(max = 400.dp)  // Maximum height for scrolling
                ) {
                    items(currencies.size) { index ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = selectedCurrencyIndex == index,
                                    onClick = { selectedCurrencyIndex = index },
                                    role = Role.RadioButton,
                                    indication = null,  // Fix: Add explicit indication
                                    interactionSource = remember { MutableInteractionSource() }
                                )
                                .padding(vertical = 8.dp, horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = selectedCurrencyIndex == index,
                                onClick = { selectedCurrencyIndex = index },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = MaterialTheme.colorScheme.primary,
                                    unselectedColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = names[index],
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val selectedCurrency = currencies.getOrNull(selectedCurrencyIndex) ?: return@TextButton

                        // Store the selected currency
                        CurrencyManager.storeCurrency(context, selectedCurrency)

                        // Show toast notification
                        Toast.makeText(
                            context,
                            if (isArabic)
                                "تم تغيير العملة إلى: ${names[selectedCurrencyIndex]}"
                            else
                                "Currency changed to: ${names[selectedCurrencyIndex]}",
                            Toast.LENGTH_SHORT
                        ).show()

                        // Restart or refresh the main activity
                        activity?.let {
                            val mainIntent = Intent(context, MainActivity::class.java).apply {
                                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                                putExtra("selected_tab", 2)
                            }
                            context.startActivity(mainIntent)
                            it.finish()
                        }

                        onCurrencySelected(selectedCurrency)
                        onDismissRequest()
                    }
                ) {
                    Text(
                        text = if (isArabic) "موافق" else "OK",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = onDismissRequest) {
                    Text(
                        text = if (isArabic) "إلغاء" else "Cancel",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        )
    }
}




@Composable
fun ExpensesCard(
    currencySymbol: String,
    expenses: List<Expense>,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isArabic = LocaleUtils.isArabic(context)
    val locale = if (isArabic) Locale("ar") else Locale.getDefault()

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFBE9E7)  // Light red background
        )
    ) {
        if (expenses.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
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


