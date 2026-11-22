package com.abrahamcardenes.lpa_presentation.components.notifications

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import com.abrahamcardenes.lpa_presentation.busesInfo.busRouteDetail.components.WawaLineNotificationReasons
import com.abrahamcardenes.lpa_presentation.theme.WawaAmarillaLimonTheme
import com.abrahamcardenes.lpa_presentation.uiModels.NotificationType

@Composable
fun NotificationMessage(
    title: String,
    notificationType: NotificationType,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    expanded: Boolean = false,
    content: (@Composable () -> Unit)? = null
) {
    val contentColor = notificationType.getContentColor()

    val optionalClickableModifier = if (onClick != null) {
        Modifier.clickable {
            onClick()
        }
    } else {
        Modifier
    }
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .clip(RoundedCornerShape(12.dp))
            .background(notificationType.getBackgroundColor())
            .border(
                width = 1.dp,
                color = notificationType.getBorderColor(),
                shape = RoundedCornerShape(12.dp)
            )
            .then(optionalClickableModifier)
            .padding(16.dp)
            .fillMaxWidth()
            .then(modifier)

    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = notificationType.getIcon(),
                contentDescription = null,
                tint = contentColor
            )
            Text(
                color = contentColor,
                text = title,
                style = MaterialTheme.typography.labelLarge
            )
        }

        AnimatedVisibility(content != null && expanded) {
            content!!()
        }
    }
}

@PreviewLightDark
@Composable
private fun NotificationMessagePreview(@PreviewParameter(NotificationTypeParamsProvider::class) notificationType: NotificationType) {
    WawaAmarillaLimonTheme {
        NotificationMessage(title = "Sábado, domingo y festivo no circula", notificationType = notificationType)
    }
}

@PreviewLightDark
@Composable
private fun NotificationMessageExpandedPreview(
    @PreviewParameter(NotificationTypeParamsProvider::class) notificationType: NotificationType
) {
    WawaAmarillaLimonTheme {
        NotificationMessage(
            title = "Sábado, domingo y festivo no circula",
            notificationType = notificationType,
            expanded = true,
            content = {
                WawaLineNotificationReasons(
                    description = "Guaguas Municipales te comunica que, a partir de las 12:00 horas de este viernes 13 de noviembre " +
                        "y hasta nuevo aviso, las líneas 9, 12 y L1 no circularán por la calle Córdoba, por motivos de seguridad",
                    affectedLines = "Líneas afectadas: 9, 12, L1",
                    notificationType = notificationType
                )
            }
        )
    }
}
