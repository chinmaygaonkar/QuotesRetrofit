package com.example.learnretrofitjc

import Post
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading: UiState()
    data class Success(val posts: List<Post>): UiState()
    data class Error(val message: String): UiState()
}
class PostViewModel : ViewModel() {
    private val repository = PostRepository()

    private  var _internalState: MutableState<UiState> = mutableStateOf(UiState.Loading)
    val state: State<UiState> = _internalState

    init {
        fetchPosts()
    }

    private fun fetchPosts() {
        viewModelScope.launch {
            delay(2000)
            _internalState.value = UiState.Loading
            try {
                val posts = repository.getPosts()
                _internalState.value = UiState.Success(posts)
            }
            catch (e: Exception) {
                _internalState.value = UiState.Error("Failed to load posts: ${e.message}")
            }
        }
    }
}