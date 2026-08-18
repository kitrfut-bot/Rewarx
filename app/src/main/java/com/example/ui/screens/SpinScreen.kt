package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.viewmodel.RewardViewModel
import kotlinx.coroutines.launch
import kotlin.math.cos
import kotlin.math.sin

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SpinScreen(navController: NavController, viewModel: RewardViewModel) {
    val spinsToday by viewModel.spinsToday.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    val rotation = remember { Animatable(0f) }
    var isSpinning by remember { mutableStateOf(false) }
    var showResult by remember { mutableStateOf(false) }
    var rewardAmount by remember { mutableStateOf(0) }
    
    val prizes = listOf(10, 25, 50, 10, 100, 250, 10, 50)
    val colors = listOf(
        MaterialTheme.colorScheme.primary, 
        MaterialTheme.colorScheme.secondary, 
        MaterialTheme.colorScheme.tertiary, 
        Color(0xFF3F51B5), 
        Color(0xFF2196F3), 
        Color(0xFF00BCD4), 
        Color(0xFF009688), 
        MaterialTheme.colorScheme.onSurfaceVariant
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Spin & Win") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background, titleContentColor = MaterialTheme.colorScheme.onBackground)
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
            Text("Spins left today: ${5 - spinsToday}", color = MaterialTheme.colorScheme.onBackground, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(32.dp))
            
            Box(contentAlignment = Alignment.TopCenter) {
                Canvas(modifier = Modifier.size(300.dp)) {
                    val radius = size.minDimension / 2
                    val sweepAngle = 360f / prizes.size
                    
                    rotate(rotation.value, pivot = Offset(size.width / 2, size.height / 2)) {
                        for (i in prizes.indices) {
                            drawArc(
                                color = colors[i],
                                startAngle = i * sweepAngle,
                                sweepAngle = sweepAngle,
                                useCenter = true,
                                size = size
                            )
                        }
                    }
                    // Draw outer ring
                    drawCircle(color = Color.White, radius = radius, style = Stroke(width = 8.dp.toPx()))
                }
                
                // Pointer
                Canvas(modifier = Modifier.size(40.dp).offset(y = (-20).dp)) {
                    val path = androidx.compose.ui.graphics.Path().apply {
                        moveTo(size.width / 2, size.height)
                        lineTo(0f, 0f)
                        lineTo(size.width, 0f)
                        close()
                    }
                    drawPath(path, color = Color.White)
                }
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Button(
                onClick = {
                    if (spinsToday >= 5) {
                        // Limit reached
                    } else if (!isSpinning) {
                        isSpinning = true
                        scope.launch {
                            val selectedIndex = (0 until prizes.size).random()
                            val targetAngle = (360f * 5) + (360f - (selectedIndex * (360f / prizes.size))) // 5 full rotations + offset
                            rewardAmount = prizes[selectedIndex]
                            
                            rotation.animateTo(
                                targetValue = targetAngle,
                                animationSpec = tween(durationMillis = 3000, easing = FastOutSlowInEasing)
                            )
                            
                            viewModel.processSpin(rewardAmount)
                            isSpinning = false
                            showResult = true
                            rotation.snapTo(targetAngle % 360f)
                        }
                    }
                },
                enabled = !isSpinning && spinsToday < 5,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(50)
            ) {
                Text(if (spinsToday < 5) "SPIN NOW" else "NO SPINS LEFT", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
        
        if (showResult) {
            AlertDialog(
                onDismissRequest = { showResult = false },
                title = { Text("Congratulations!") },
                text = { Text("You won $rewardAmount coins!") },
                confirmButton = {
                    Button(onClick = { showResult = false }) {
                        Text("Awesome")
                    }
                }
            )
        }
    }
}
