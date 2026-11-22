package com.abrahamcardenes.lpa_domain.models.staticApp.busRoutes

typealias Desc = String
typealias Title = String

data class BusRouteWarning(
    val header: Title,
    val text: Desc,
    val affectedLines: String
)
