package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: String = "default_user_id",
    val name: String = "Guest User",
    val referralCode: String = "RX123456",
    val totalCoins: Int = 0,
    val lifetimeEarned: Int = 0,
    val lifetimeRedeemed: Int = 0
)

@Entity(tableName = "transactions")
data class WalletTransaction(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val timestamp: Long = System.currentTimeMillis(),
    val type: String, // "SPIN", "SCRATCH", "AD", "REFERRAL", "WITHDRAWAL"
    val amount: Int,
    val status: String // "COMPLETED", "PENDING", "REJECTED"
)

@Entity(tableName = "activity_attempts")
data class ActivityAttempt(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val activityType: String, // "SPIN", "SCRATCH", "AD"
    val timestamp: Long = System.currentTimeMillis(),
    val amountWon: Int
)

@Entity(tableName = "withdrawals")
data class Withdrawal(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val method: String, // "UPI", "GOOGLE_PLAY"
    val details: String, // e.g. UPI ID
    val amountCoins: Int,
    val status: String = "PENDING",
    val timestamp: Long = System.currentTimeMillis()
)
