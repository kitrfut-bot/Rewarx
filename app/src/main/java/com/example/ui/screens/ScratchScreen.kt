package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.viewmodel.RewardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScratchScreen(navController: NavController, viewModel: RewardViewModel) {
    val scratchesToday by viewModel.scratchesToday.collectAsStateWithLifecycle()
    var isScratched by remember { mutableStateOf(false) }
    var rewardAmount by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scratch Card") },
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Scratch cards left today: ${5 - scratchesToday}", color = MaterialTheme.colorScheme.onBackground, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(32.dp))

            Box(
                modifier = Modifier
                    .size(250.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (isScratched) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.primary)
                    .clickable(enabled = !isScratched && scratchesToday < 5) {
                        rewardAmount = listOf(10, 25, 50, 100).random()
                        isScratched = true
                        viewModel.processScratch(rewardAmount)
                    },
                contentAlignment = Alignment.Center
            ) {
                if (isScratched) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("You Won!", color = MaterialTheme.colorScheme.tertiary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Text("$rewardAmount Coins", color = MaterialTheme.colorScheme.onBackground, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Text("Tap to Scratch", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            if (isScratched) {
                Button(
                    onClick = { isScratched = false },
                    enabled = scratchesToday < 5,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(50)
                ) {
                    Text("Next Card", fontSize = 18.sp)
                }
            }
        }
    }
}
