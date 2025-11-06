package com.learning.ui.screens.track_list.states

import kotlinx.serialization.Serializable

sealed class TrackUiModel {
    data class Data(val data: List<TrackingData>) : TrackUiModel()
    data class ShowEditDialog(val selected: TrackingData) : TrackUiModel()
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

    object DialogClosed: TrackEvent()
}

