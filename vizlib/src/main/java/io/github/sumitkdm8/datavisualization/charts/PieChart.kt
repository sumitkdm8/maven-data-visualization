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
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import io.github.sumitkdm8.datavisualization.callbacks.ChartError
import io.github.sumitkdm8.datavisualization.callbacks.ErrorCode
import io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadError
import io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadSuccess
import io.github.sumitkdm8.datavisualization.models.ChartConfig
import io.github.sumitkdm8.datavisualization.models.PieChartData

/**
 * Displays a pie chart with animated segments.
 *
 * This composable renders a pie chart based on the provided data,
 * with support for animations, legends, and labels.
 *
 * Example usage:
 * ```kotlin
 * PieChart(
 *     data = PieChartData(
 *         segments = listOf(
 *             PieSegment("Category A", 30f, Color.Red),
 *             PieSegment("Category B", 70f, Color.Blue)
 *         )
 *     ),
 *     onSuccess = { message -> Log.d("Chart", message) },
 *     onError = { error -> Log.e("Chart", error.message) }
 * )
 * ```
 *
 * @param data The pie chart data to display
 * @param modifier Modifier for the chart container
 * @param config Configuration options for the chart appearance
 * @param onSuccess Callback invoked when chart renders successfully
 * @param onError Callback invoked when an error occurs
 *
 * @since 1.0.0
 */
@Composable
fun PieChart(
    data: PieChartData,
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
                    code = if (data.segments.isEmpty()) ErrorCode.EMPTY_DATA else ErrorCode.INVALID_DATA,
                    message = "Pie chart data is invalid. Ensure segments are not empty and all values are positive."
                )
            )
            return@LaunchedEffect
        }
        onSuccess?.onSuccess("Pie chart loaded successfully with ${data.segments.size} segments")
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
        
        // Pie Chart Canvas
        if (data.isValid()) {
            Canvas(
                modifier = Modifier
                    .size(200.dp)
                    .padding(16.dp)
            ) {
                val total = data.totalValue()
                var startAngle = -90f // Start from top
                
                data.segments.forEach { segment ->
                    val sweepAngle = (segment.value / total) * 360f * animationProgress.value
                    
                    drawArc(
                        color = segment.color,
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = true,
                        size = size
                    )
                    
                    // Draw segment border
                    drawArc(
                        color = segment.color.copy(alpha = 0.3f),
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = true,
                        size = size,
                        style = Stroke(width = 2f)
                    )
                    
                    startAngle += sweepAngle
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Legend
            if (config.showLegend) {
                PieChartLegend(data = data, config = config)
            }
        }
    }
}

/**
 * Displays the legend for a pie chart.
 */
@Composable
private fun PieChartLegend(
    data: PieChartData,
    config: ChartConfig
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {
        data.segments.forEach { segment ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Color indicator
                Canvas(modifier = Modifier.size(16.dp)) {
                    drawCircle(color = segment.color)
                }
                
                Spacer(modifier = Modifier.width(8.dp))
                
                // Label and value
                if (config.showLabels) {
                    val percentage = (segment.value / data.totalValue()) * 100
                    Text(
                        text = "${segment.label}: ${segment.value} (${String.format("%.1f", percentage)}%)",
                        style = MaterialTheme.typography.bodySmall
                    )
                } else {
                    Text(
                        text = segment.label,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}
