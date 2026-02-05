package io.github.sumitkdm8.datavisualization.models

import androidx.compose.ui.graphics.Color

/**
 * Base sealed class for all chart data types in the Data Visualization library.
 *
 * This sealed class ensures type safety and allows for exhaustive
 * when expressions when handling different chart types.
 *
 * @since 1.0.0
 */
sealed class ChartData

/**
 * Data model for Pie Chart visualization.
 *
 * Represents a pie chart with multiple segments, where each segment
 * shows a portion of the whole.
 *
 * Example usage:
 * ```kotlin
 * val pieData = PieChartData(
 *     title = "Sales by Category",
 *     segments = listOf(
 *         PieSegment("Electronics", 450f, Color.Blue),
 *         PieSegment("Clothing", 320f, Color.Green),
 *         PieSegment("Food", 280f, Color(0xFFFFA726))
 *     )
 * )
 * ```
 *
 * @property segments List of pie chart segments (must not be empty)
 * @property title Optional title for the chart
 *
 * @since 1.0.0
 */
data class PieChartData(
    val segments: List<PieSegment>,
    val title: String? = null
) : ChartData() {
    
    /**
     * Validates the pie chart data.
     *
     * @return true if data is valid (non-empty segments with positive values), false otherwise
     */
    fun isValid(): Boolean {
        return segments.isNotEmpty() && segments.all { it.value > 0 }
    }
    
    /**
     * Calculates the total value of all segments.
     *
     * @return Sum of all segment values
     */
    fun totalValue(): Float = segments.sumOf { it.value.toDouble() }.toFloat()
}

/**
 * Represents a single segment in a pie chart.
 *
 * @property label The label for this segment
 * @property value The numeric value (must be positive)
 * @property color The color to render this segment
 *
 * @since 1.0.0
 */
data class PieSegment(
    val label: String,
    val value: Float,
    val color: Color
)

/**
 * Data model for Bar Chart visualization.
 *
 * Supports both vertical and horizontal bar charts with customizable styling.
 *
 * Example usage:
 * ```kotlin
 * val barData = BarChartData(
 *     title = "Monthly Revenue",
 *     bars = listOf(
 *         Bar("Jan", 120f, Color.Blue),
 *         Bar("Feb", 150f, Color.Green),
 *         Bar("Mar", 180f, Color(0xFFFFA726))
 *     ),
 *     orientation = BarOrientation.VERTICAL
 * )
 * ```
 *
 * @property bars List of bars to display (must not be empty)
 * @property title Optional title for the chart
 * @property maxValue Optional maximum value for the Y-axis (auto-calculated if null)
 * @property orientation Orientation of bars (vertical or horizontal)
 *
 * @since 1.0.0
 */
data class BarChartData(
    val bars: List<Bar>,
    val title: String? = null,
    val maxValue: Float? = null,
    val orientation: BarOrientation = BarOrientation.VERTICAL
) : ChartData() {
    
    /**
     * Validates the bar chart data.
     *
     * @return true if data is valid (non-empty bars with non-negative values), false otherwise
     */
    fun isValid(): Boolean {
        return bars.isNotEmpty() && bars.all { it.value >= 0 }
    }
    
    /**
     * Gets the maximum value from all bars or the specified maxValue.
     *
     * @return The maximum value for scaling the chart
     */
    fun getMaxValue(): Float {
        return maxValue ?: bars.maxOfOrNull { it.value } ?: 0f
    }
}

/**
 * Represents a single bar in a bar chart.
 *
 * @property label The label for this bar
 * @property value The numeric value (must be non-negative)
 * @property color The color to render this bar
 *
 * @since 1.0.0
 */
data class Bar(
    val label: String,
    val value: Float,
    val color: Color
)

/**
 * Orientation options for bar charts.
 *
 * @since 1.0.0
 */
enum class BarOrientation {
    /** Vertical bars (default) */
    VERTICAL,
    /** Horizontal bars */
    HORIZONTAL
}

/**
 * Data model for Line Chart visualization.
 *
 * Supports single or multiple lines with optional data points and grid.
 *
 * Example usage:
 * ```kotlin
 * val lineData = LineChartData(
 *     title = "User Growth",
 *     lines = listOf(
 *         Line(
 *             label = "Active Users",
 *             points = listOf(
 *                 Point(0f, 100f),
 *                 Point(1f, 150f),
 *                 Point(2f, 200f)
 *             ),
 *             color = Color.Blue
 *         )
 *     ),
 *     showPoints = true,
 *     showGrid = true
 * )
 * ```
 *
 * @property lines List of lines to display (supports multi-line charts, must not be empty)
 * @property title Optional title for the chart
 * @property showPoints Whether to show data points on the line
 * @property showGrid Whether to show grid lines
 *
 * @since 1.0.0
 */
data class LineChartData(
    val lines: List<Line>,
    val title: String? = null,
    val showPoints: Boolean = true,
    val showGrid: Boolean = true
) : ChartData() {
    
    /**
     * Validates the line chart data.
     *
     * @return true if data is valid (non-empty lines with at least 2 points each), false otherwise
     */
    fun isValid(): Boolean {
        return lines.isNotEmpty() && lines.all { it.points.size >= 2 }
    }
    
    /**
     * Gets the minimum and maximum X values across all lines.
     *
     * @return Pair of (minX, maxX)
     */
    fun getXRange(): Pair<Float, Float> {
        val allX = lines.flatMap { it.points.map { point -> point.x } }
        return Pair(allX.minOrNull() ?: 0f, allX.maxOrNull() ?: 0f)
    }
    
    /**
     * Gets the minimum and maximum Y values across all lines.
     *
     * @return Pair of (minY, maxY)
     */
    fun getYRange(): Pair<Float, Float> {
        val allY = lines.flatMap { it.points.map { point -> point.y } }
        return Pair(allY.minOrNull() ?: 0f, allY.maxOrNull() ?: 0f)
    }
}

/**
 * Represents a single line in a line chart.
 *
 * @property label The label for this line
 * @property points List of data points (must have at least 2 points)
 * @property color The color to render this line
 * @property strokeWidth Width of the line stroke in pixels
 *
 * @since 1.0.0
 */
data class Line(
    val label: String,
    val points: List<Point>,
    val color: Color,
    val strokeWidth: Float = 3f
)

/**
 * Represents a single point in a line chart.
 *
 * @property x The X coordinate
 * @property y The Y coordinate
 *
 * @since 1.0.0
 */
data class Point(
    val x: Float,
    val y: Float
)

/**
 * Data model for Calendar visualization.
 *
 * Displays a month calendar with highlighted events.
 *
 * Example usage:
 * ```kotlin
 * val calendarData = CalendarData(
 *     title = "Events Calendar",
 *     month = 2,
 *     year = 2026,
 *     events = listOf(
 *         CalendarEvent(14, "Valentine's Day", Color.Red),
 *         CalendarEvent(20, "Meeting", Color.Blue)
 *     )
 * )
 * ```
 *
 * @property events List of calendar events
 * @property title Optional title for the calendar
 * @property month The month to display (1-12)
 * @property year The year to display (must be positive)
 *
 * @since 1.0.0
 */
data class CalendarData(
    val events: List<CalendarEvent>,
    val title: String? = null,
    val month: Int,
    val year: Int
) : ChartData() {
    
    /**
     * Validates the calendar data.
     *
     * @return true if month is 1-12 and year is positive, false otherwise
     */
    fun isValid(): Boolean {
        return month in 1..12 && year > 0
    }
}

/**
 * Represents a single event in a calendar.
 *
 * @property day The day of the month (1-31)
 * @property label The event label
 * @property color The color to highlight this event
 *
 * @since 1.0.0
 */
data class CalendarEvent(
    val day: Int,
    val label: String,
    val color: Color
)
