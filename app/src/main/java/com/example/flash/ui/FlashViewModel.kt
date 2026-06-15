package com.example.flash.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flash.network.FlashApi
import com.example.flash.ui.data.InternetItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FlashViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(FlashUiState()) //it holds information about how app looks and works.
    val uiState : StateFlow<FlashUiState> = _uiState.asStateFlow()

    private val _isVisible = MutableStateFlow<Boolean>(true)
    val isVisible: StateFlow<Boolean> = _isVisible.asStateFlow()

    var itemUiState : ItemUiState by mutableStateOf(ItemUiState.Loading)
        private set

    private val _cartItems = MutableStateFlow<List<InternetItem>>(emptyList())
    val cartItems : StateFlow<List<InternetItem>> get() = _cartItems.asStateFlow()

    private var internetJob : Job? = null
    private var screenJob : Job? = null

    sealed interface ItemUiState{

        data class Success(val items : List<InternetItem>) : ItemUiState
        object Loading : ItemUiState
        object Error : ItemUiState
    }
    fun addToCart(item : InternetItem){
        _cartItems.value = _cartItems.value + item
    }
    fun removeFromCart(item : InternetItem) {
        _cartItems.value = _cartItems.value - item
    }
    fun updateClickText(updatedText: String){
        _uiState.update {
            it.copy(
                clickStatus = updatedText
            )
        }
    }
    fun updateSelectedCategory(updatedCategory: Int){
        _uiState.update {
            it.copy(
                selectedCategory = updatedCategory
            )
        }
    }
    fun toggleVisibility(){ _isVisible.value = false }

    fun getFlashItems(){
        internetJob = viewModelScope.launch {
            try {
                val listResult = FlashApi.retrofitService.getItems()
                itemUiState = ItemUiState.Success(listResult)

            }catch (e : Exception){
                itemUiState = ItemUiState.Error
                toggleVisibility()
                screenJob?.cancel()
            }
        }
    }

    init {
        screenJob = viewModelScope.launch(Dispatchers.Default) {
            delay(3000)
            toggleVisibility()
        }
        getFlashItems()
    }
}