package com.endgames.myweather

import androidx.compose.runtime.Composable
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.*
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

class WeatherWidget : GlanceAppWidget() {

    @Composable
    override suspend fun provideGlance(
        context: android.content.Context,
        id: GlanceId
    ) {
        provideContent {
            Column(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Навои",
                    style = TextStyle(
                        fontSize = 18.sp,
                        color = ColorProvider(Color(0xFF202A3A))
                    )
                )

                Text(
                    text = "Загрузка погоды...",
                    style = TextStyle(fontSize = 14.sp)
                )
            }
        }
    }
}
