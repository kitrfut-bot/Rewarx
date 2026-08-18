package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Calendar

class RewardRepository(private val dao: RewardDao) {

    val userFlow: Flow<User?> = dao.getUserFlow()
    val transactions: Flow<List<WalletTransaction>> = dao.getTransactions()
    val withdrawals: Flow<List<Withdrawal>> = dao.getWithdrawals()

    suspend fun initUser() {
        if (dao.getUser() == null) {
            dao.insertUser(User())
        }
    }

    suspend fun recordSpinReward(amount: Int): Boolean {
        val user = dao.getUser() ?: return false
        dao.processReward(user.id, "SPIN", amount, "SPIN")
        return true
    }

    suspend fun recordScratchReward(amount: Int): Boolean {
        val user = dao.getUser() ?: return false
        dao.processReward(user.id, "SCRATCH", amount, "SCRATCH")
        return true
    }

    suspend fun recordAdReward(amount: Int): Boolean {
        val user = dao.getUser() ?: return false
        dao.processReward(user.id, "AD", amount, "AD_REWARD")
        return true
    }
    
    suspend fun recordReferralReward(amount: Int): Boolean {
        val user = dao.getUser() ?: return false
        dao.processReward(user.id, "REFERRAL", amount, "REFERRAL")
        return true
    }

    suspend fun requestWithdrawal(method: String, details: String, amount: Int): Result<Unit> {
        val user = dao.getUser() ?: return Result.failure(Exception("User not found"))
        if (user.totalCoins < amount) {
            return Result.failure(Exception("Insufficient coins"))
        }
        dao.deductCoins(user.id, amount)
        dao.insertTransaction(WalletTransaction(userId = user.id, type = "WITHDRAWAL", amount = -amount, status = "PENDING"))
        dao.insertWithdrawal(Withdrawal(userId = user.id, method = method, details = details, amountCoins = amount))
        return Result.success(Unit)
    }

    suspend fun getSpinsToday(): Int {
        return dao.getActivityCountToday("SPIN", getStartOfDay())
    }

    suspend fun getScratchesToday(): Int {
        return dao.getActivityCountToday("SCRATCH", getStartOfDay())
    }
    
    suspend fun getAdsToday(): Int {
        return dao.getActivityCountToday("AD", getStartOfDay())
    }

    private fun getStartOfDay(): Long {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }
}
