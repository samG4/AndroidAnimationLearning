package com.learning.ui.screens.track_list.states

import kotlinx.serialization.Serializable

sealed class TrackUiModel {
    data object Loading : TrackUiModel()
    data class Data(
        val data: List<TrackingData>,
        val selectedTrack: TrackingData? = null
    ) : TrackUiModel()
}

@Serializable
data class TrackingData(
    val id: String,
    val expense: String,
    val method: String,
    val amount: String,
)

sealed class TrackEvent {
    data class UpdateData(val data: TrackingData) : TrackEvent()
    data class EventClicked(val data: TrackingData) : TrackEvent()

    object DialogClosed : TrackEvent()
}

