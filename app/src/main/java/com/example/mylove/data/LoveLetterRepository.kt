package com.example.mylove.data

import android.util.Log
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.generationConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TravelItineraryRepository(private val apiKey: String) {

    companion object {
        private const val TAG = "TravelRepository"
    }

    init {
        Log.d(TAG, "TravelItineraryRepository initialized")
        Log.d(TAG, "Using Google Generative AI")
        Log.d(TAG, "API Key length: ${apiKey.length} characters")
        Log.d(TAG, "Model: gemini-2.0-flash-exp")
    }

    private val generativeModel = GenerativeModel(
        modelName = "gemini-2.0-flash",
        apiKey = apiKey,
        generationConfig = generationConfig {
            temperature = 0.8f
            topK = 40
            topP = 0.95f
            maxOutputTokens = 2048
        }
    )

    suspend fun generateItinerary(
        travelerName: String,
        budgetCategory: String,
        budgetRange: String,
        groupSize: String,
        preferences: String
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            Log.d(TAG, "Starting itinerary generation...")
            Log.d(TAG, "Budget: $budgetCategory ($budgetRange)")
            Log.d(TAG, "Group Size: $groupSize")
            Log.d(TAG, "Preferences: ${preferences.ifEmpty { "None" }}")

            val prompt = buildItineraryPrompt(
                travelerName,
                budgetCategory,
                budgetRange,
                groupSize,
                preferences
            )

            Log.d(TAG, "Prompt length: ${prompt.length} characters")
            Log.v(TAG, "Full prompt: $prompt")

            Log.d(TAG, "Calling Gemini API...")
            val response = generativeModel.generateContent(prompt)

            val resultText = response.text ?: "Unable to generate itinerary. Please try again."
            Log.d(TAG, "API call successful! Response length: ${resultText.length} characters")
            Log.v(TAG, "Generated itinerary: $resultText")

            Result.success(resultText)
        } catch (e: Exception) {
            Log.e(TAG, "Error generating itinerary: ${e.message}", e)
            Log.e(TAG, "Error type: ${e.javaClass.simpleName}")
            e.printStackTrace()
            Result.failure(e)
        }
    }

    private fun buildItineraryPrompt(
        travelerName: String,
        budgetCategory: String,
        budgetRange: String,
        groupSize: String,
        preferences: String
    ): String {
        val greeting = if (travelerName.isNotBlank()) "for $travelerName" else ""

        return """
            Create a detailed one-day travel itinerary for Mati City, Davao Oriental, Philippines $greeting.

            Budget: $budgetCategory ($budgetRange)
            Group Size: $groupSize
            Preferences: ${preferences.ifEmpty { "General tourism and sightseeing" }}

            IMPORTANT: Mati City is known for:
            - 🏖️ Beautiful beaches (Dahican Beach - famous surfing spot with white sand)
            - 🦕 Sleeping Dinosaur Island (iconic rock formation)
            - ⛰️ Mount Hamiguitan (UNESCO World Heritage Site with unique flora)
            - 🦞 Fresh seafood and local cuisine
            - 🏄 Water sports (surfing, snorkeling, island hopping)
            - 💧 Scenic waterfalls and lush coastlines

            Generate a detailed, visually engaging itinerary with this EXACT FORMAT:

            🌅 MORNING ADVENTURE (6:00 AM - 12:00 PM)
            

            📍 **[Activity Name]** | [Time]
            [Detailed description of the activity]
            💰 Cost: ₱[amount]
            🚗 Transport: [details]

            🍳 **Breakfast at [Restaurant Name]**
            [Description of food/ambiance]
            💰 Cost: ₱[amount]

         

            ☀️ AFTERNOON EXPLORATION (12:00 PM - 6:00 PM)


            📍 **[Activity Name]** | [Time]
            [Detailed description]
            💰 Cost: ₱[amount]
            🚗 Transport: [details]

            🍽️ **Lunch at [Restaurant Name]**
            [Description]
            💰 Cost: ₱[amount]

            

            🌆 EVENING RELAXATION (6:00 PM - 10:00 PM)
            

            📍 **[Activity Name]** | [Time]
            [Detailed description]
            💰 Cost: ₱[amount]

            🍴 **Dinner at [Restaurant Name]**
            [Description]
            💰 Cost: ₱[amount]

        

            💵 BUDGET BREAKDOWN
          
            🍽️ Food & Dining: ₱[amount]
            🎯 Activities & Entrance: ₱[amount]
            🚗 Transportation: ₱[amount]
            ✨ Miscellaneous: ₱[amount]
         
            📊 **TOTAL: ₱[amount]**

          

            💡 INSIDER TIPS
         
            ✓ [Practical tip 1 about Mati City]
            ✓ [Practical tip 2 about timing/weather]
            ✓ [What to bring/wear]

            Requirements:
            - Stay within $budgetRange
            - Perfect for $groupSize
            - Focus on: ${preferences.ifEmpty { "general tourism" }}
            - Use emojis for visual appeal
            - Use divider lines (━) for sections
            - Bold (**text**) for emphasis
            - Be specific with times, costs, and locations
            - Make it engaging and exciting!

            Use EXACTLY the format above with emojis and dividers for a beautiful, professional itinerary.
        """.trimIndent()
    }
}
