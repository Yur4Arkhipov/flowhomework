package com.example.flowhomework.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flowhomework.data.Item
import com.example.flowhomework.data.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

data class UiState(
    val items: List<Item> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

open class FlowViewModel : ViewModel() {
    private val repository = Repository()

    private val _uiState = MutableStateFlow(UiState())
    open val uiState: StateFlow<UiState> = _uiState

    init {
        load()
    }

    private fun load() {
        viewModelScope.launch {
            repository.getCombinedData()
                .catch { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = error.message
                    )
                }
                .collect { items ->
                    _uiState.value = UiState(
                        items = items,
                        isLoading = false,
                        error = null
                    )
                }
        }
    }
}