package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.viewmodel.RewardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WithdrawScreen(navController: NavController, viewModel: RewardViewModel) {
    val user by viewModel.user.collectAsStateWithLifecycle()
    var method by remember { mutableStateOf("UPI") }
    var details by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }
    var message by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Withdraw Rewards") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Available Balance", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f))
                    Text("${user?.totalCoins ?: 0} Coins", color = MaterialTheme.colorScheme.tertiary, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    Text("Minimum withdrawal: 10,000 Coins (₹100)", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(
                    onClick = { method = "UPI" },
                    colors = ButtonDefaults.buttonColors(containerColor = if (method == "UPI") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface),
                    modifier = Modifier.weight(1f),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(50)
                ) { Text("UPI", color = if (method == "UPI") MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onBackground) }
                
                Button(
                    onClick = { method = "GOOGLE_PLAY" },
                    colors = ButtonDefaults.buttonColors(containerColor = if (method == "GOOGLE_PLAY") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface),
                    modifier = Modifier.weight(1f),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(50)
                ) { Text("Google Play", color = if (method == "GOOGLE_PLAY") MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onBackground) }
            }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = details,
                onValueChange = { details = it },
                label = { Text(if (method == "UPI") "Enter UPI ID" else "Enter Email Address") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = amountText,
                onValueChange = { amountText = it },
                label = { Text("Coins to Withdraw") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            message?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    val coins = amountText.toIntOrNull() ?: 0
                    if (coins < 10000) {
                        message = "Minimum 10,000 coins required."
                        return@Button
                    }
                    if (coins > (user?.totalCoins ?: 0)) {
                        message = "Insufficient balance."
                        return@Button
                    }
                    if (details.isBlank()) {
                        message = "Please enter valid details."
                        return@Button
                    }
                    
                    isLoading = true
                    viewModel.requestWithdrawal(method, details, coins) { success, err ->
                        isLoading = false
                        if (success) {
                            message = "Withdrawal request submitted! It will be reviewed by admins."
                            details = ""
                            amountText = ""
                        } else {
                            message = err ?: "Withdrawal failed."
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                enabled = !isLoading,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(50)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(24.dp))
                } else {
                    Text("Submit Request")
                }
            }
        }
    }
}
