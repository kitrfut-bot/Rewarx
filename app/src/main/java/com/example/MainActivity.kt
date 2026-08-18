package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.data.AppDatabase
import com.example.data.RewardRepository
import com.example.ui.RewardXApp
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.RewardViewModel
import com.example.viewmodel.RewardViewModelFactory
import com.google.android.gms.ads.MobileAds

class MainActivity : ComponentActivity() {
    private lateinit var db: AppDatabase
    private lateinit var repository: RewardRepository
    private lateinit var viewModel: RewardViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Initialize AdMob
        MobileAds.initialize(this) {}
        
        // Initialize Database
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "rewardx-database"
        ).build()
        
        repository = RewardRepository(db.rewardDao())
        
        val factory = RewardViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[RewardViewModel::class.java]

        setContent {
            MyApplicationTheme {
                RewardXApp(viewModel)
            }
        }
    }
}
