package com.example.openrootmanager

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.openrootmanager.root.SuClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RootViewModel : ViewModel() {
    private val _result = MutableStateFlow<SuClient.Result?>(null)
    val result: StateFlow<SuClient.Result?> = _result

    fun checkRoot() = viewModelScope.launch {
        _result.value = SuClient.checkAccess()
    }
}
