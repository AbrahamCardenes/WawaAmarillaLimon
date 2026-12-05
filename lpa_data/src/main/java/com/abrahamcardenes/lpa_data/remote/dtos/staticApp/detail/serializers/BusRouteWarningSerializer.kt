package com.abrahamcardenes.lpa_data.remote.dtos.staticApp.detail.serializers

import com.abrahamcardenes.lpa_data.remote.dtos.staticApp.detail.BusRouteWarningDto
import kotlinx.serialization.builtins.nullable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.JsonTransformingSerializer

object BusRouteWarningSerializer : JsonTransformingSerializer<BusRouteWarningDto?>(
    BusRouteWarningDto.serializer().nullable
) {
    override fun transformDeserialize(element: JsonElement): JsonElement =
        if (element is JsonPrimitive && element.isString && element.content.isBlank()) {
            JsonNull
        } else {
            element
        }
}
