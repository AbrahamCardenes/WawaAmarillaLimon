package com.abrahamcardenes.lpa_data.remote.dtos.staticApp.detail

import com.abrahamcardenes.lpa_data.jsons.staticapp.StaticAppJsons
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.runner.junit4.BehaviorSpec
import kotlinx.serialization.json.Json

class BusRouteDtoTest : BehaviorSpec({
    val json = Json { ignoreUnknownKeys = true }

    given("a successful API response") {
        then("maps response body to BusRouteDto correctly") {
            val staticLinesDto = json.decodeFromString<BusRouteDto>(StaticAppJsons.detailResponse200)
            staticLinesDto shouldBeEqual BusRouteDto(
                line = "13",
                name = "Mercado de Vegueta - Tres Palmas",
                color = "rgb(185, 102, 161)",
                nodes = listOf("Mercado de Vegueta", "Tres Palmas"),
                variantsGo = listOf(
                    VariantsDto(
                        type = "A",
                        name = "Mercado de Vegueta - Tres Palmas",
                        color = "rgb(185, 102, 161)"
                    )
                ),
                variantsBack = listOf(
                    VariantsDto(
                        type = "B",
                        name = "Tres Palmas - Mercado de Vegueta",
                        color = "rgb(185, 102, 161)"
                    )
                ),
                stops = listOf(
                    RouteStopsDto(
                        number = "993",
                        name = "Mercado de Vegueta",
                        longitude = "-15.41300107",
                        latitude = "28.10265634",
                        node = "Mercado de Vegueta",
                        variants = listOf("A")
                    ),
                    RouteStopsDto(
                        number = "936",
                        name = "Tres Palmas",
                        latitude = "28.06985503",
                        longitude = "-15.42283358",
                        node = "Mercado de Vegueta",
                        variants = listOf("A")
                    ),
                    RouteStopsDto(
                        number = "936",
                        name = "Tres Palmas",
                        latitude = "28.06985503",
                        longitude = "-15.42283358",
                        node = "Tres Palmas",
                        variants = listOf("B")
                    ),
                    RouteStopsDto(
                        number = "993",
                        name = "Mercado de Vegueta",
                        latitude = "28.10265634",
                        longitude = "-15.41300107",
                        node = "Tres Palmas",
                        variants = listOf("B")
                    )
                ),
                schedule = listOf(
                    ScheduleStaticaDto(
                        node = "Mercado de Vegueta",
                        tipology = "De lunes a viernes",
                        time = "06:55",
                        color = "rgb(245, 245, 245)"
                    ),
                    ScheduleStaticaDto(
                        node = "Mercado de Vegueta",
                        tipology = "Sábado",
                        time = "08:05",
                        color = "rgba(0, 0, 0, 0)"
                    ),
                    ScheduleStaticaDto(
                        node = "Mercado de Vegueta",
                        tipology = "Domingo y festivo",
                        time = "07:50",
                        color = "rgb(245, 245, 245)"
                    ),

                    ScheduleStaticaDto(
                        node = "Tres Palmas",
                        tipology = "De lunes a viernes",
                        time = "06:10",
                        color = "rgb(245, 245, 245)"
                    ),
                    ScheduleStaticaDto(
                        node = "Tres Palmas",
                        tipology = "Sábado",
                        time = "07:10",
                        color = "rgb(245, 245, 245)",
                        variant = "F"
                    ),
                    ScheduleStaticaDto(
                        node = "Tres Palmas",
                        tipology = "Domingo y festivo",
                        time = "08:35",
                        color = "rgba(0, 0, 0, 0)"
                    )
                )
            )
        }

        `when`("the response contains empty values") {
            then("it should do the mapping putting default values") {
                val staticLinesDto = json.decodeFromString<BusRouteDto>(StaticAppJsons.detailResponse200WithEmptyLatituteLongitude)
                staticLinesDto shouldBeEqual BusRouteDto(
                    line = "13",
                    name = "Mercado de Vegueta - Tres Palmas",
                    color = "rgb(185, 102, 161)",
                    nodes = listOf("Mercado de Vegueta", "Tres Palmas"),
                    variantsGo = emptyList(),
                    variantsBack = emptyList(),
                    stops = listOf(
                        RouteStopsDto(
                            number = "993",
                            name = "Mercado de Vegueta",
                            longitude = "-15.41300107",
                            latitude = "",
                            node = "Mercado de Vegueta",
                            variants = listOf("A")
                        ),
                        RouteStopsDto(
                            number = "936",
                            name = "Tres Palmas",
                            longitude = "",
                            latitude = "28.06985503",
                            node = "Tres Palmas",
                            variants = listOf("B")
                        )
                    ),
                    schedule = emptyList()
                )
            }
        }

        `when`("the response contains a warning") {
            then("it should map the warning content") {
                val staticLinesDto = json.decodeFromString<BusRouteDto>(StaticAppJsons.detailResponse200WithWarningContent)
                staticLinesDto shouldBeEqual BusRouteDto(
                    line = "12",
                    name = "Puerto - Hoya de La Plata",
                    color = "rgb(226, 0, 26)",
                    nodes = listOf("Puerto", "Hoya de La Plata"),
                    variantsGo = listOf(
                        VariantsDto(
                            type = "A",
                            name = "Puerto - Hoya de La Plata",
                            color = "rgb(226, 0, 26)"
                        )
                    ),
                    variantsBack = listOf(
                        VariantsDto(
                            type = "B",
                            name = "Hoya de La Plata - Puerto",
                            color = "rgb(226, 0, 26)"
                        )
                    ),
                    stops = listOf(
                        RouteStopsDto(
                            number = "935",
                            name = "Manuel Becerra (Puerto)",
                            longitude = "-15.42225443",
                            latitude = "28.15000855",
                            node = "Puerto",
                            variants = listOf("A")
                        ),
                        RouteStopsDto(
                            number = "934",
                            name = "Hoya de la Plata",
                            longitude = "-15.41803838",
                            latitude = "28.06973839",
                            node = "Hoya de La Plata",
                            variants = listOf("B")
                        )
                    ),
                    schedule = listOf(
                        ScheduleStaticaDto(
                            node = "Puerto",
                            tipology = "De lunes a viernes",
                            time = "06:00",
                            color = "rgb(245, 245, 245)"
                        ),
                        ScheduleStaticaDto(
                            node = "Hoya de La Plata",
                            tipology = "De lunes a viernes",
                            time = "06:00",
                            color = "rgb(245, 245, 245)"
                        )
                    ),
                    warning = BusRouteWarningDto(
                        header = "Líneas 9, 12 y L1 modifican sus recorridos en la calle Córdoba por seguridad",
                        text = "Las líneas 9, 12 y L1 no circulan por la calle Córdoba por motivos de seguridad.",
                        affectedLines = "9, 12, L1"
                    )
                )
            }
        }

        `when`("the response contains empty warning") {
            then("it should map the warning to null value") {
                val staticLinesDto = json.decodeFromString<BusRouteDto>(StaticAppJsons.detailResponse200WithEmptyWarning)
                staticLinesDto shouldBeEqual BusRouteDto(
                    line = "12",
                    name = "Puerto - Hoya de La Plata",
                    color = "rgb(226, 0, 26)",
                    nodes = listOf("Puerto", "Hoya de La Plata"),
                    variantsGo = listOf(
                        VariantsDto(
                            type = "A",
                            name = "Puerto - Hoya de La Plata",
                            color = "rgb(226, 0, 26)"
                        )
                    ),
                    variantsBack = listOf(
                        VariantsDto(
                            type = "B",
                            name = "Hoya de La Plata - Puerto",
                            color = "rgb(226, 0, 26)"
                        )
                    ),
                    stops = listOf(
                        RouteStopsDto(
                            number = "935",
                            name = "Manuel Becerra (Puerto)",
                            longitude = "-15.42225443",
                            latitude = "28.15000855",
                            node = "Puerto",
                            variants = listOf("A")
                        ),
                        RouteStopsDto(
                            number = "934",
                            name = "Hoya de la Plata",
                            longitude = "-15.41803838",
                            latitude = "28.06973839",
                            node = "Hoya de La Plata",
                            variants = listOf("B")
                        )
                    ),
                    schedule = listOf(
                        ScheduleStaticaDto(
                            node = "Puerto",
                            tipology = "De lunes a viernes",
                            time = "06:00",
                            color = "rgb(245, 245, 245)"
                        ),
                        ScheduleStaticaDto(
                            node = "Hoya de La Plata",
                            tipology = "De lunes a viernes",
                            time = "06:00",
                            color = "rgb(245, 245, 245)"
                        )
                    ),
                    warning = null
                )
            }
        }
    }
})
