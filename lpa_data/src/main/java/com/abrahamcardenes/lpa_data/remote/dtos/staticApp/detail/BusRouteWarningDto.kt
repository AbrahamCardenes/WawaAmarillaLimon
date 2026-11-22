package com.abrahamcardenes.lpa_data.remote.dtos.staticApp.detail

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BusRouteWarningDto(
    @SerialName(value = "header")
    val header: String,
    @SerialName(value = "text")
    val text: String,
    @SerialName(value = "affectedLines")
    val affectedLines: String
)
