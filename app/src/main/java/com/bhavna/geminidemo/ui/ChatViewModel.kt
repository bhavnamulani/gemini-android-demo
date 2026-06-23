package com.bhavna.geminidemo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bhavna.geminidemo.data.GeminiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    // Repository — our connection to Gemini
    private val repository = GeminiRepository()

    // Messages list — stores chat history
    private val _messages = MutableStateFlow<List<Pair<String, Boolean>>>(emptyList())
    val messages: StateFlow<List<Pair<String, Boolean>>> = _messages

    // Loading state — shows progress when waiting for Gemini
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // Send message function
    fun sendMessage(userMessage: String) {
        if (userMessage.isBlank()) return

        // Add user message to chat
        _messages.value = _messages.value + Pair(userMessage, true)

        // Call Gemini in background
        viewModelScope.launch {
            _isLoading.value = true
            val response = repository.sendMessage(userMessage)
            // Add Gemini response to chat
            _messages.value = _messages.value + Pair(response, false)
            _isLoading.value = false
        }
    }
}