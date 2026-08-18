package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface RewardDao {
    @Query("SELECT * FROM users LIMIT 1")
    fun getUserFlow(): Flow<User?>

    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getUser(): User?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Query("UPDATE users SET totalCoins = totalCoins + :amount, lifetimeEarned = lifetimeEarned + :amount WHERE id = :userId")
    suspend fun addCoins(userId: String, amount: Int)

    @Query("UPDATE users SET totalCoins = totalCoins - :amount, lifetimeRedeemed = lifetimeRedeemed + :amount WHERE id = :userId")
    suspend fun deductCoins(userId: String, amount: Int)

    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    fun getTransactions(): Flow<List<WalletTransaction>>

    @Insert
    suspend fun insertTransaction(transaction: WalletTransaction)

    @Insert
    suspend fun insertActivityAttempt(attempt: ActivityAttempt)

    @Query("SELECT COUNT(*) FROM activity_attempts WHERE activityType = :type AND timestamp > :startOfDay")
    suspend fun getActivityCountToday(type: String, startOfDay: Long): Int

    @Insert
    suspend fun insertWithdrawal(withdrawal: Withdrawal)
    
    @Query("SELECT * FROM withdrawals ORDER BY timestamp DESC")
    fun getWithdrawals(): Flow<List<Withdrawal>>

    @Transaction
    suspend fun processReward(userId: String, activityType: String, amount: Int, description: String) {
        addCoins(userId, amount)
        insertTransaction(WalletTransaction(userId = userId, type = description, amount = amount, status = "COMPLETED"))
        insertActivityAttempt(ActivityAttempt(userId = userId, activityType = activityType, amountWon = amount))
    }
}
