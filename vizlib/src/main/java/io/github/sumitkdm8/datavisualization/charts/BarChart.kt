package io.github.sumitkdm8.datavisualization.charts

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import io.github.sumitkdm8.datavisualization.callbacks.ChartError
import io.github.sumitkdm8.datavisualization.callbacks.ErrorCode
import io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadError
import io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadSuccess
import io.github.sumitkdm8.datavisualization.models.Bar
import io.github.sumitkdm8.datavisualization.models.BarChartData
import io.github.sumitkdm8.datavisualization.models.BarOrientation
import io.github.sumitkdm8.datavisualization.models.ChartConfig

/**
 * Displays a bar chart with animated bars.
 *
 * Supports both vertical and horizontal orientations with
 * customizable colors, labels, and animations.
 *
 * Example usage:
 * ```kotlin
 * BarChart(
 *     data = BarChartData(
 *         bars = listOf(
 *             Bar("Jan", 100f, Color.Blue),
 *             Bar("Feb", 150f, Color.Green)
 *         )
 *     )
 * )
 * ```
 *
 * @param data The bar chart data to display
 * @param modifier Modifier for the chart container
 * @param config Configuration options for the chart appearance
 * @param onSuccess Callback invoked when chart renders successfully
 * @param onError Callback invoked when an error occurs
 *
 * @since 1.0.0
 */
@Composable
fun BarChart(
    data: BarChartData,
    modifier: Modifier = Modifier,
    config: ChartConfig = ChartConfig.Default,
    onSuccess: OnChartLoadSuccess? = null,
    onError: OnChartLoadError? = null
) {
    // Validate data
    LaunchedEffect(data) {
        if (!data.isValid()) {
            onError?.onError(
                ChartError(
                    code = if (data.bars.isEmpty()) ErrorCode.EMPTY_DATA else ErrorCode.INVALID_DATA,
                    message = "Bar chart data is invalid. Ensure bars are not empty and all values are non-negative."
                )
            )
            return@LaunchedEffect
        }
        onSuccess?.onSuccess("Bar chart loaded successfully with ${data.bars.size} bars")
    }
    
    // Animation
    val animationProgress = remember { Animatable(0f) }
    
    LaunchedEffect(data, config.animationEnabled) {
        if (config.animationEnabled) {
            animationProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = config.animationDuration)
            )
        } else {
            animationProgress.snapTo(1f)
        }
    }
    
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(config.chartPadding),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Title
        data.title?.let { title ->
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        
        // Bar Chart Canvas
        if (data.isValid()) {
            when (data.orientation) {
                BarOrientation.VERTICAL -> VerticalBarChart(data, animationProgress.value, config)
                BarOrientation.HORIZONTAL -> HorizontalBarChart(data, animationProgress.value, config)
            }
        }
    }
}

/**
 * Renders vertical bars.
 */
@Composable
private fun VerticalBarChart(
    data: BarChartData,
    animationProgress: Float,
    config: ChartConfig
) {
    val maxValue = data.getMaxValue()
    
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .padding(16.dp)
    ) {
        val barWidth = size.width / (data.bars.size * 2f)
        val chartHeight = size.height - 40f // Leave space for labels
        
        data.bars.forEachIndexed { index, bar ->
            val barHeight = (bar.value / maxValue) * chartHeight * animationProgress
            val x = (index * 2 + 1) * barWidth
            val y = size.height - barHeight - 30f
            
            // Draw bar
            drawRoundRect(
                color = bar.color,
                topLeft = Offset(x - barWidth / 2, y),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(8f, 8f)
            )
        }
    }
    
    // Labels
    if (config.showLabels) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            data.bars.forEach { bar ->
                Text(
                    text = bar.label,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.weight(1f),
                    // Center align text
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}

/**
 * Renders horizontal bars.
 */
@Composable
private fun HorizontalBarChart(
    data: BarChartData,
    animationProgress: Float,
    config: ChartConfig
) {
    val maxValue = data.getMaxValue()
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        data.bars.forEach { bar ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Label
                if (config.showLabels) {
                    Text(
                        text = bar.label,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.width(80.dp)
                    )
                }
                
                // Bar
                Canvas(
                    modifier = Modifier
                        .weight(1f)
                        .height(24.dp)
                ) {
                    val barWidth = (bar.value / maxValue) * size.width * animationProgress
                    
                    drawRoundRect(
                        color = bar.color,
                        topLeft = Offset(0f, 0f),
                        size = Size(barWidth, size.height),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                }
                
                // Value
                if (config.showLabels) {
                    Text(
                        text = bar.value.toInt().toString(),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }
    }
}
