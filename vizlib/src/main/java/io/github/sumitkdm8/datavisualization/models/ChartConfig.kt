package io.github.sumitkdm8.datavisualization.models

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Configuration options for chart appearance and behavior.
 *
 * This class allows customization of global chart properties like legends,
 * labels, animations, and padding.
 *
 * Example usage:
 * ```kotlin
 * val config = ChartConfig(
 *     showLegend = true,
 *     animationEnabled = true,
 *     animationDuration = 1500,
 *     backgroundColor = Color.White
 * )
 * ```
 *
 * @property showLegend Whether to display the legend
 * @property showLabels Whether to display data labels directly on the chart
 * @property animationEnabled Whether to render with animations
 * @property animationDuration Duration of animations in milliseconds
 * @property chartPadding Padding around the chart content
 * @property backgroundColor Background color of the chart container
 *
 * @since 1.0.0
 */
data class ChartConfig(
    val showLegend: Boolean = true,
    val showLabels: Boolean = true,
    val animationEnabled: Boolean = true,
    val animationDuration: Int = 1000,
    val chartPadding: Dp = 16.dp,
    val backgroundColor: Color = Color.Transparent
) {
    companion object {
        /**
         * Default configuration with legends, labels, and 1s animation.
         */
        val Default = ChartConfig()
        
        /**
         * Minimal configuration without legend or labels.
         * Useful for dashboard tiles or small views.
         */
        val Minimal = ChartConfig(
            showLegend = false,
            showLabels = false
        )
        
        /**
         * Compact configuration optimized for small spaces.
         * Hides legend, reduces padding, keeps labels.
         */
        val Compact = ChartConfig(
            showLegend = false,
            showLabels = true,
            chartPadding = 8.dp
        )
    }
}
