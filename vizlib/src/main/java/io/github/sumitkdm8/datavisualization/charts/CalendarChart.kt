package io.github.sumitkdm8.datavisualization.charts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.sumitkdm8.datavisualization.callbacks.ChartError
import io.github.sumitkdm8.datavisualization.callbacks.ErrorCode
import io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadError
import io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadSuccess
import io.github.sumitkdm8.datavisualization.models.CalendarData
import io.github.sumitkdm8.datavisualization.models.CalendarEvent
import io.github.sumitkdm8.datavisualization.models.ChartConfig
import java.util.Calendar

/**
 * Displays a calendar view with highlighted events.
 *
 * Shows a month calendar with event indicators and colors.
 *
 * Example usage:
 * ```kotlin
 * CalendarChart(
 *     data = CalendarData(
 *         month = 2,
 *         year = 2026,
 *         events = listOf(
 *             CalendarEvent(14, "Valentine's Day", Color.Red)
 *         )
 *     )
 * )
 * ```
 *
 * @param data The calendar data to display
 * @param modifier Modifier for the calendar container
 * @param config Configuration options for the calendar appearance
 * @param onSuccess Callback invoked when calendar renders successfully
 * @param onError Callback invoked when an error occurs
 *
 * @since 1.0.0
 */
@Composable
fun CalendarChart(
    data: CalendarData,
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
                    code = ErrorCode.INVALID_DATA,
                    message = "Calendar data is invalid. Month must be 1-12 and year must be positive."
                )
            )
            return@LaunchedEffect
        }
        onSuccess?.onSuccess("Calendar loaded successfully for ${data.month}/${data.year}")
    }
    
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(config.chartPadding)
    ) {
        // Title
        data.title?.let { title ->
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
        
        // Month/Year header
        Text(
            text = getMonthName(data.month) + " ${data.year}",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            textAlign = TextAlign.Center
        )
        
        // Day headers
        val dayHeaders = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            dayHeaders.forEach { day ->
                Text(
                    text = day,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Calendar grid
        if (data.isValid()) {
            CalendarGrid(data = data)
        }
        
        // Event legend
        if (config.showLegend && data.events.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            CalendarLegend(data = data)
        }
    }
}

/**
 * Renders the calendar grid with days.
 */
@Composable
private fun CalendarGrid(data: CalendarData) {
    // Calculate calendar layout using java.util.Calendar (API 1+)
    val calendar = Calendar.getInstance()
    calendar.set(data.year, data.month - 1, 1) // Month is 0-indexed in Calendar
    
    val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
    val firstDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK) - 1 // 0 = Sunday
    
    // Create list of day cells (including empty cells for alignment)
    val cells = mutableListOf<Int?>()
    repeat(firstDayOfWeek) { cells.add(null) }
    repeat(daysInMonth) { cells.add(it + 1) }
    
    // Calculate number of rows needed
    val totalCells = cells.size
    val rows = (totalCells + 6) / 7 // Ceiling division
    val gridHeight = (rows * 48).dp // Each row is approximately 48dp (40dp cell + 8dp padding)
    
    LazyVerticalGrid(
        columns = GridCells.Fixed(7),
        modifier = Modifier
            .fillMaxWidth()
            .height(gridHeight), // Fixed height to avoid infinite constraints
        userScrollEnabled = false
    ) {
        items(cells) { day ->
            CalendarDayCell(
                day = day,
                events = data.events.filter { it.day == day }
            )
        }
    }
}

/**
 * Renders a single day cell in the calendar.
 */
@Composable
private fun CalendarDayCell(
    day: Int?,
    events: List<CalendarEvent>
) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .padding(4.dp)
            .then(
                if (events.isNotEmpty()) {
                    Modifier
                        .clip(CircleShape)
                        .background(events.first().color.copy(alpha = 0.3f))
                        .border(2.dp, events.first().color, CircleShape)
                } else {
                    Modifier
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        day?.let {
            Text(
                text = it.toString(),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

/**
 * Displays the legend for calendar events.
 */
@Composable
private fun CalendarLegend(data: CalendarData) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Events:",
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        data.events.distinctBy { it.label }.forEach { event ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(event.color)
                )
                
                Spacer(modifier = Modifier.width(8.dp))
                
                Text(
                    text = "${event.label} (Day ${event.day})",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

/**
 * Gets the month name from month number.
 */
private fun getMonthName(month: Int): String {
    return when (month) {
        1 -> "January"
        2 -> "February"
        3 -> "March"
        4 -> "April"
        5 -> "May"
        6 -> "June"
        7 -> "July"
        8 -> "August"
        9 -> "September"
        10 -> "October"
        11 -> "November"
        12 -> "December"
        else -> "Unknown"
    }
}
