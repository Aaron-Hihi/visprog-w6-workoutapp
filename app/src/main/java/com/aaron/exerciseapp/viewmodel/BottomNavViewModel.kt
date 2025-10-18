package com.aaron.exerciseapp.viewmodel

import androidx.lifecycle.ViewModel
import com.aaron.exerciseapp.routing.AppView
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class BottomNavViewModel : ViewModel() {

    /* ==============================
    ============  STATES ============
    ============================== */
    private val _currentTab = MutableStateFlow(AppView.ProfileScreen)
    val currentTab: StateFlow<AppView> = _currentTab


    /* ==============================
    =========== FUNCTIONS ===========
    ============================== */
    fun selectTab(tab: AppView) {
        _currentTab.value = tab
    }
}