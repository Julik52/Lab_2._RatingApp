package com.example.ratingapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ratingapp.model.VoteOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class VoteViewModel : ViewModel() {
    private val _options = MutableStateFlow<List<VoteOption>>(emptyList())

    val sortedOptions: StateFlow<List<VoteOption>> = _options
        .map { list -> list.sortedByDescending { it.votes } }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val leader: StateFlow<VoteOption?> = _options
        .map { list ->
            if (list.isEmpty() || list.all { it.votes == 0 }) null
            else list.maxByOrNull { it.votes }
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, null)

    fun addOption(name: String) {
        if (name.isNotBlank()) {
            _options.value = _options.value + VoteOption(name = name)
        }
    }

    fun vote(id: String) {
        _options.value = _options.value.map { option ->
            if (option.id == id) option.copy(votes = option.votes + 1) else option
        }
    }
}