package com.learning.ui.screens.track_list.viewmodel

import androidx.compose.animation.core.copy
import androidx.lifecycle.ViewModel
import com.learning.ui.screens.track_list.states.TrackEvent
import com.learning.ui.screens.track_list.states.TrackUiModel
import com.learning.ui.screens.track_list.states.TrackUiModel.*
import com.learning.ui.screens.track_list.states.TrackingData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class TrackingDataViewModel @Inject constructor() : ViewModel() {
    private val _uiState: MutableStateFlow<TrackUiModel> =
        MutableStateFlow(TrackUiModel.Data(emptyList()))
    val uiState: StateFlow<TrackUiModel> = _uiState.asStateFlow()

    private val trackingListData = mutableListOf(
        TrackingData(id = "1", expense = "Rent", method = "Bank Transfer", amount = "100"),
        TrackingData(id = "2", expense = "Insurance", method = "NEFT", amount = "1000"),
        TrackingData(id = "3", expense = "Groceries", method = "Cash", amount = "400"),
        TrackingData(id = "4", expense = "Utilities", method = "Credit Card", amount = "500"),
        TrackingData(id = "5", expense = "Bill", method = "Wallet", amount = "600"),
        TrackingData(id = "6", expense = "Games", method = "Credit Card", amount = "700"),
        TrackingData(id = "7", expense = "Study", method = "Cash", amount = "800"),
    )

    init {
        makeTrackingList()
    }

    private fun makeTrackingList() {
        _uiState.value = TrackUiModel.Data(trackingListData)
    }

    fun notifyTrackingDataChange(trackEvent: TrackEvent) {
        when (trackEvent) {
            is TrackEvent.EventClicked -> {
                val currentState = _uiState.value
                if (currentState is TrackUiModel.Data) {
                    _uiState.value = currentState.copy(
                        selectedTrack = trackEvent.data
                    )
                }
            }

            is TrackEvent.UpdateData -> {
                val index = trackingListData.indexOfFirst { it.id == trackEvent.data.id }
                if (index > -1) {
                    trackingListData[index] = trackEvent.data
                }
                _uiState.value = TrackUiModel.Data(trackingListData, selectedTrack = null)
            }

            TrackEvent.DialogClosed -> {
                _uiState.value = TrackUiModel.Data(trackingListData, selectedTrack = null)
            }
        }
    }
}