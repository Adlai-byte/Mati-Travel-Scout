package com.example.mylove.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mylove.data.TravelItineraryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TravelUiState(
    val travelerName: String = "",
    val budgetCategory: BudgetCategory = BudgetCategory.BUDGET,
    val groupSize: GroupSize = GroupSize.SOLO,
    val preferences: String = "",
    val generatedItinerary: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

enum class BudgetCategory(val label: String, val range: String) {
    BUDGET("Budget", "₱2,000 - ₱5,000"),
    MID_RANGE("Mid-Range", "₱5,000 - ₱10,000"),
    LUXURY("Luxury", "₱10,000+")
}

enum class GroupSize(val label: String) {
    SOLO("Solo"),
    COUPLE("Couple"),
    FAMILY("Family (3-5)"),
    GROUP("Group (6+)")
}

class TravelViewModel(private val repository: TravelItineraryRepository) : ViewModel() {

    companion object {
        private const val TAG = "TravelViewModel"
    }

    private val _uiState = MutableStateFlow(TravelUiState())
    val uiState: StateFlow<TravelUiState> = _uiState.asStateFlow()

    init {
        Log.d(TAG, "TravelViewModel initialized")
        Log.d(TAG, "Initial state: ${_uiState.value}")
    }

    fun updateTravelerName(name: String) {
        Log.v(TAG, "Traveler name updated: $name")
        _uiState.value = _uiState.value.copy(travelerName = name)
    }

    fun updateBudgetCategory(category: BudgetCategory) {
        Log.v(TAG, "Budget category updated: ${category.label}")
        _uiState.value = _uiState.value.copy(budgetCategory = category)
    }

    fun updateGroupSize(size: GroupSize) {
        Log.v(TAG, "Group size updated: ${size.label}")
        _uiState.value = _uiState.value.copy(groupSize = size)
    }

    fun updatePreferences(preferences: String) {
        Log.v(TAG, "Preferences updated: ${preferences.take(50)}${if (preferences.length > 50) "..." else ""}")
        _uiState.value = _uiState.value.copy(preferences = preferences)
    }

    fun generateItinerary() {
        val currentState = _uiState.value

        Log.d(TAG, "========================================")
        Log.d(TAG, "Generate Itinerary Button Clicked")
        Log.d(TAG, "========================================")
        Log.d(TAG, "Traveler: ${currentState.travelerName.ifEmpty { "Anonymous" }}")
        Log.d(TAG, "Budget: ${currentState.budgetCategory.label} (${currentState.budgetCategory.range})")
        Log.d(TAG, "Group: ${currentState.groupSize.label}")
        Log.d(TAG, "Preferences: ${currentState.preferences.ifEmpty { "None" }}")

        viewModelScope.launch {
            Log.d(TAG, "Setting loading state to true...")
            _uiState.value = currentState.copy(isLoading = true, error = null)

            Log.d(TAG, "Calling repository.generateItinerary()...")
            val result = repository.generateItinerary(
                travelerName = currentState.travelerName,
                budgetCategory = currentState.budgetCategory.label,
                budgetRange = currentState.budgetCategory.range,
                groupSize = currentState.groupSize.label,
                preferences = currentState.preferences
            )

            result.fold(
                onSuccess = { itinerary ->
                    Log.d(TAG, "✅ SUCCESS! Itinerary generated successfully")
                    Log.d(TAG, "Itinerary preview: ${itinerary.take(100)}...")
                    _uiState.value = currentState.copy(
                        generatedItinerary = itinerary,
                        isLoading = false,
                        error = null
                    )
                    Log.d(TAG, "UI state updated with itinerary")
                },
                onFailure = { exception ->
                    Log.e(TAG, "❌ FAILURE! Error generating itinerary")
                    Log.e(TAG, "Exception type: ${exception.javaClass.simpleName}")
                    Log.e(TAG, "Exception message: ${exception.message}")
                    Log.e(TAG, "Stack trace:", exception)

                    val errorMessage = "Error: ${exception.message ?: "Unknown error occurred"}"
                    _uiState.value = currentState.copy(
                        isLoading = false,
                        error = errorMessage
                    )
                    Log.d(TAG, "UI state updated with error: $errorMessage")
                }
            )
            Log.d(TAG, "========================================")
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun clearItinerary() {
        _uiState.value = _uiState.value.copy(generatedItinerary = "")
    }
}
