package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.RewardRepository
import com.example.data.User
import com.example.data.WalletTransaction
import com.example.data.Withdrawal
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RewardViewModel(private val repository: RewardRepository) : ViewModel() {

    val user: StateFlow<User?> = repository.userFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val transactions: StateFlow<List<WalletTransaction>> = repository.transactions.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val withdrawals: StateFlow<List<Withdrawal>> = repository.withdrawals.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val spinsToday = MutableStateFlow(0)
    val scratchesToday = MutableStateFlow(0)
    val adsToday = MutableStateFlow(0)

    init {
        viewModelScope.launch {
            repository.initUser()
            refreshActivityCounts()
        }
    }

    private suspend fun refreshActivityCounts() {
        spinsToday.value = repository.getSpinsToday()
        scratchesToday.value = repository.getScratchesToday()
        adsToday.value = repository.getAdsToday()
    }

    fun processSpin(amount: Int) {
        viewModelScope.launch {
            repository.recordSpinReward(amount)
            refreshActivityCounts()
        }
    }

    fun processScratch(amount: Int) {
        viewModelScope.launch {
            repository.recordScratchReward(amount)
            refreshActivityCounts()
        }
    }

    fun processAdReward(amount: Int) {
        viewModelScope.launch {
            repository.recordAdReward(amount)
            refreshActivityCounts()
        }
    }
    
    fun processReferral(amount: Int) {
        viewModelScope.launch {
            repository.recordReferralReward(amount)
        }
    }

    fun requestWithdrawal(method: String, details: String, amount: Int, onResult: (Boolean, String?) -> Unit) {
        viewModelScope.launch {
            val result = repository.requestWithdrawal(method, details, amount)
            if (result.isSuccess) {
                onResult(true, null)
            } else {
                onResult(false, result.exceptionOrNull()?.message)
            }
        }
    }
}
