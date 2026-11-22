package com.abrahamcardenes.lpa_data.data.mappers

import com.abrahamcardenes.lpa_data.remote.dtos.staticApp.detail.BusRouteDto
import com.abrahamcardenes.lpa_data.remote.dtos.staticApp.detail.BusRouteWarningDto
import com.abrahamcardenes.lpa_data.remote.dtos.staticApp.detail.RouteStopsDto
import com.abrahamcardenes.lpa_data.remote.dtos.staticApp.detail.ScheduleStaticaDto
import com.abrahamcardenes.lpa_data.remote.dtos.staticApp.detail.VariantsDto
import com.abrahamcardenes.lpa_domain.models.common.WawaColor.Companion.buildWawaColorFrom
import com.abrahamcardenes.lpa_domain.models.staticApp.busRoutes.BusRoute
import com.abrahamcardenes.lpa_domain.models.staticApp.busRoutes.BusRouteWarning
import com.abrahamcardenes.lpa_domain.models.staticApp.busRoutes.BusSchedule
import com.abrahamcardenes.lpa_domain.models.staticApp.busRoutes.RouteStop
import com.abrahamcardenes.lpa_domain.models.staticApp.busRoutes.Variants

fun BusRouteDto.toDomain(): BusRoute = BusRoute(
    line = line,
    name = name,
    color = buildWawaColorFrom(color),
    nodes = nodes,
    variantsGo = variantsGo.toVariantsDomain(),
    variantsBack = variantsBack.toVariantsDomain(),
    stops = stops.toStopsDomain(),
    schedules = schedule.map { it.toDomain() },
    warning = warning?.toDomain()
)

fun List<VariantsDto>.toVariantsDomain(): List<Variants> = this.map { variantDto ->
    Variants(
        type = variantDto.type,
        name = variantDto.name,
        color = buildWawaColorFrom(variantDto.color)
    )
}

fun List<RouteStopsDto>.toStopsDomain(): List<RouteStop> = this.map { routeStopDto ->
    RouteStop(
        number = routeStopDto.number,
        name = routeStopDto.name,
        gpsCoordinates = routeStopDto.getGpsCoordinates(),
        variants = routeStopDto.variants.map { it },
        node = routeStopDto.node
    )
}

fun ScheduleStaticaDto.toDomain(): BusSchedule = BusSchedule(
    node = node,
    typology = tipology,
    time = time,
    color = buildWawaColorFrom(color),
    variantLetter = variant
)

fun BusRouteWarningDto.toDomain(): BusRouteWarning = BusRouteWarning(
    header = header,
    text = text,
    affectedLines = affectedLines
)
