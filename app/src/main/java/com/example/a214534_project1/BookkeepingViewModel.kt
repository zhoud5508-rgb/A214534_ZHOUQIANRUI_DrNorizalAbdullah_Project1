package com.example.a214534_project1

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class Transaction(
    val name: String,
    val amount: Double,
    val isIncome: Boolean,
    val date: String = "Just now"
)

class BookkeepingViewModel : ViewModel() {

    var transactions by mutableStateOf(
        listOf(
            Transaction("Food", 15.00, false, "Today"),
            Transaction("Transport", 5.00, false, "Yesterday"),
            Transaction("Allowance", 500.00, true, "Yesterday")
        )
    )
        private set

    var selectedTransaction by mutableStateOf<Transaction?>(null)
        private set

    private val startingIncome = 1500.00

    val totalIncome: Double
        get() = startingIncome +
                transactions.filter { it.isIncome }.sumOf { it.amount }

    val totalExpense: Double
        get() = transactions.filter { !it.isIncome }.sumOf { it.amount }

    val balance: Double
        get() = totalIncome - totalExpense

    fun addTransaction(
        name: String,
        amount: Double,
        isIncome: Boolean
    ) {
        val newTransaction = Transaction(
            name = name,
            amount = amount,
            isIncome = isIncome
        )

        transactions = listOf(newTransaction) + transactions
    }

    fun selectTransaction(transaction: Transaction) {
        selectedTransaction = transaction
    }
}