package io.github.sumitkdm8.datavisualization.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadError
import io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadSuccess
import io.github.sumitkdm8.datavisualization.charts.BarChart
import io.github.sumitkdm8.datavisualization.charts.CalendarChart
import io.github.sumitkdm8.datavisualization.charts.LineChart
import io.github.sumitkdm8.datavisualization.charts.PieChart
import io.github.sumitkdm8.datavisualization.models.BarChartData
import io.github.sumitkdm8.datavisualization.models.CalendarData
import io.github.sumitkdm8.datavisualization.models.ChartConfig
import io.github.sumitkdm8.datavisualization.models.ChartData
import io.github.sumitkdm8.datavisualization.models.LineChartData
import io.github.sumitkdm8.datavisualization.models.PieChartData

/**
 * Data model for the dashboard screen.
 *
 * @property title Dashboard title
 * @property charts List of charts to display
 *
 * @since 1.0.0
 */
data class DashboardData(
    val title: String = "Dashboard",
    val charts: List<DashboardChart>
)

/**
 * Represents a chart item in the dashboard.
 *
 * @property chartData The chart data (can be any ChartData type)
 * @property config Optional chart-specific configuration
 *
 * @since 1.0.0
 */
data class DashboardChart(
    val chartData: ChartData,
    val config: ChartConfig = ChartConfig.Default
)

/**
 * Displays a dashboard with multiple charts in a scrollable grid.
 *
 * This composable provides a complete dashboard screen with
 * multiple visualization types arranged in cards.
 *
 * Example usage:
 * ```kotlin
 * DashboardScreen(
 *     dashboardData = DashboardData(
 *         title = "Sales Dashboard",
 *         charts = listOf(
 *             DashboardChart(pieChartData),
 *             DashboardChart(barChartData)
 *         )
 *     )
 * )
 * ```
 *
 * @param dashboardData The dashboard data containing all charts
 * @param modifier Modifier for the dashboard container
 * @param onSuccess Callback invoked when charts render successfully
 * @param onError Callback invoked when an error occurs
 *
 * @since 1.0.0
 */
@Composable
fun DashboardScreen(
    dashboardData: DashboardData,
    modifier: Modifier = Modifier,
    onSuccess: OnChartLoadSuccess? = null,
    onError: OnChartLoadError? = null
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Dashboard title
        Text(
            text = dashboardData.title,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        // Charts
        dashboardData.charts.forEach { dashboardChart ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(modifier = Modifier.padding(16.dp)) {
                    when (val data = dashboardChart.chartData) {
                        is PieChartData -> PieChart(
                            data = data,
                            config = dashboardChart.config,
                            onSuccess = onSuccess,
                            onError = onError
                        )
                        
                        is BarChartData -> BarChart(
                            data = data,
                            config = dashboardChart.config,
                            onSuccess = onSuccess,
                            onError = onError
                        )
                        
                        is LineChartData -> LineChart(
                            data = data,
                            config = dashboardChart.config,
                            onSuccess = onSuccess,
                            onError = onError
                        )
                        
                        is CalendarData -> CalendarChart(
                            data = data,
                            config = dashboardChart.config,
                            onSuccess = onSuccess,
                            onError = onError
                        )
                    }
                }
            }
        }
    }
}
