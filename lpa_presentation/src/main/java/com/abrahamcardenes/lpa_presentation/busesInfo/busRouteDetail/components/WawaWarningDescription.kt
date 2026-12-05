package com.abrahamcardenes.lpa_presentation.busesInfo.busRouteDetail.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import com.abrahamcardenes.lpa_domain.models.staticApp.busRoutes.Desc
import com.abrahamcardenes.lpa_presentation.components.notifications.NotificationTypeParamsProvider
import com.abrahamcardenes.lpa_presentation.components.notifications.getContentColor
import com.abrahamcardenes.lpa_presentation.theme.WawaAmarillaLimonTheme
import com.abrahamcardenes.lpa_presentation.uiModels.NotificationType

@Composable
fun WawaLineNotificationReasons(
    description: Desc,
    affectedLines: String,
    notificationType: NotificationType,
    modifier: Modifier = Modifier
) {
    val contentColor = notificationType.getContentColor()
    Column(modifier = modifier) {
        Text(
            color = contentColor,
            text = affectedLines,
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            color = contentColor,
            text = description,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@PreviewLightDark
@Composable
private fun WawaLineNotificationReasonsPreview(
    @PreviewParameter(NotificationTypeParamsProvider::class) notificationType: NotificationType
) {
    WawaAmarillaLimonTheme {
        WawaLineNotificationReasons(
            description = "Guaguas Municipales te comunica que, a partir de las 12:00 horas de este viernes 13 de noviembre " +
                "y hasta nuevo aviso, las líneas 9, 12 y L1 no circularán por la calle Córdoba, por motivos de seguridad",
            affectedLines = "Líneas afectadas: 9, 12, L1",
            notificationType = notificationType
        )
    }
}
