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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import io.github.sumitkdm8.datavisualization.callbacks.ChartError
import io.github.sumitkdm8.datavisualization.callbacks.ErrorCode
import io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadError
import io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadSuccess
import io.github.sumitkdm8.datavisualization.models.ChartConfig
import io.github.sumitkdm8.datavisualization.models.LineChartData

/**
 * Displays a line chart with smooth curves and data points.
 *
 * Supports multiple lines, grid lines, and animated rendering.
 *
 * Example usage:
 * ```kotlin
 * LineChart(
 *     data = LineChartData(
 *         lines = listOf(
 *             Line(
 *                 label = "Sales",
 *                 points = listOf(Point(0f, 10f), Point(1f, 20f)),
 *                 color = Color.Blue
 *             )
 *         )
 *     )
 * )
 * ```
 *
 * @param data The line chart data to display
 * @param modifier Modifier for the chart container
 * @param config Configuration options for the chart appearance
 * @param onSuccess Callback invoked when chart renders successfully
 * @param onError Callback invoked when an error occurs
 *
 * @since 1.0.0
 */
@Composable
fun LineChart(
    data: LineChartData,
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
                    code = if (data.lines.isEmpty()) ErrorCode.EMPTY_DATA else ErrorCode.INVALID_DATA,
                    message = "Line chart data is invalid. Ensure each line has at least 2 points."
                )
            )
            return@LaunchedEffect
        }
        onSuccess?.onSuccess("Line chart loaded successfully with ${data.lines.size} line(s)")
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
        
        // Line Chart Canvas
        if (data.isValid()) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .padding(16.dp)
            ) {
                val (minX, maxX) = data.getXRange()
                val (minY, maxY) = data.getYRange()
                
                val xRange = maxX - minX
                val yRange = maxY - minY
                
                // Draw grid if enabled
                if (data.showGrid) {
                    val gridColor = androidx.compose.ui.graphics.Color.Gray.copy(alpha = 0.2f)
                    
                    // Horizontal grid lines
                    for (i in 0..4) {
                        val y = size.height * (i / 4f)
                        drawLine(
                            color = gridColor,
                            start = Offset(0f, y),
                            end = Offset(size.width, y),
                            strokeWidth = 1f
                        )
                    }
                    
                    // Vertical grid lines
                    for (i in 0..4) {
                        val x = size.width * (i / 4f)
                        drawLine(
                            color = gridColor,
                            start = Offset(x, 0f),
                            end = Offset(x, size.height),
                            strokeWidth = 1f
                        )
                    }
                }
                
                // Draw each line
                data.lines.forEach { line ->
                    val path = Path()
                    val visiblePoints = (line.points.size * animationProgress.value).toInt()
                    
                    if (visiblePoints >= 2) {
                        line.points.take(visiblePoints).forEachIndexed { index, point ->
                            val x = ((point.x - minX) / xRange) * size.width
                            val y = size.height - ((point.y - minY) / yRange) * size.height
                            
                            if (index == 0) {
                                path.moveTo(x, y)
                            } else {
                                path.lineTo(x, y)
                            }
                        }
                        
                        // Draw line
                        drawPath(
                            path = path,
                            color = line.color,
                            style = Stroke(width = line.strokeWidth)
                        )
                        
                        // Draw points if enabled
                        if (data.showPoints) {
                            line.points.take(visiblePoints).forEach { point ->
                                val x = ((point.x - minX) / xRange) * size.width
                                val y = size.height - ((point.y - minY) / yRange) * size.height
                                
                                drawCircle(
                                    color = line.color,
                                    radius = 6f,
                                    center = Offset(x, y)
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Legend
            if (config.showLegend && data.lines.size > 1) {
                LineChartLegend(data = data)
            }
        }
    }
}

/**
 * Displays the legend for a line chart.
 */
@Composable
private fun LineChartLegend(data: LineChartData) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        data.lines.forEach { line ->
            Row(
                modifier = Modifier.padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Canvas(modifier = Modifier.size(16.dp)) {
                    drawCircle(color = line.color)
                }
                
                Spacer(modifier = Modifier.width(4.dp))
                
                Text(
                    text = line.label,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
