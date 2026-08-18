package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.viewmodel.RewardViewModel

@Composable
fun EarnScreen(navController: NavController, viewModel: RewardViewModel) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 16.dp, end = 16.dp, top = 32.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Earn Coins", color = MaterialTheme.colorScheme.tertiary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
        item {
            val buttonColors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary)
            Button(onClick = { navController.navigate("spin") }, modifier = Modifier.fillMaxWidth().height(56.dp), colors = buttonColors, shape = androidx.compose.foundation.shape.RoundedCornerShape(50)) { Text("Spin & Win", fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.navigate("scratch") }, modifier = Modifier.fillMaxWidth().height(56.dp), colors = buttonColors, shape = androidx.compose.foundation.shape.RoundedCornerShape(50)) { Text("Scratch Cards", fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.navigate("watch_ads") }, modifier = Modifier.fillMaxWidth().height(56.dp), colors = buttonColors, shape = androidx.compose.foundation.shape.RoundedCornerShape(50)) { Text("Watch Ads", fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.navigate("refer") }, modifier = Modifier.fillMaxWidth().height(56.dp), colors = buttonColors, shape = androidx.compose.foundation.shape.RoundedCornerShape(50)) { Text("Refer & Earn", fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
        }
    }
}

@Composable
fun WalletScreen(navController: NavController, viewModel: RewardViewModel) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 16.dp, end = 16.dp, top = 32.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Wallet", color = MaterialTheme.colorScheme.tertiary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
        item {
            val buttonColors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary)
            Button(onClick = { navController.navigate("withdraw") }, modifier = Modifier.fillMaxWidth().height(56.dp), colors = buttonColors, shape = androidx.compose.foundation.shape.RoundedCornerShape(50)) { Text("Withdraw", fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.navigate("history") }, modifier = Modifier.fillMaxWidth().height(56.dp), colors = buttonColors, shape = androidx.compose.foundation.shape.RoundedCornerShape(50)) { Text("Transaction History", fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
        }
    }
}

@Composable
fun ProfileScreen(navController: NavController, viewModel: RewardViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 16.dp, end = 16.dp, top = 32.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Profile Screen", color = MaterialTheme.colorScheme.tertiary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
    }
}
