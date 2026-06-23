package com.bhavna.geminidemo.data

import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend

class GeminiRepository {

    private val model = Firebase.ai(
        backend = GenerativeBackend.googleAI()
    ).generativeModel("gemini-2.5-flash")

    suspend fun sendMessage(userMessage: String): String {
        return try {
            val response = model.generateContent(userMessage)
            // Clean markdown symbols
            response.text
                ?.replace("**", "")
                ?.replace("*", "•")
                ?.trim()
                ?: "No response received"
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }
}