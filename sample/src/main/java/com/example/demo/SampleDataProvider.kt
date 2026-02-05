package com.example.demo

import androidx.compose.ui.graphics.Color
import io.github.sumitkdm8.datavisualization.dashboard.DashboardChart
import io.github.sumitkdm8.datavisualization.dashboard.DashboardData
import io.github.sumitkdm8.datavisualization.models.*

/**
 * Provides sample data for demonstrating the Data Visualization library.
 */
object SampleDataProvider {
    
    /**
     * Sample pie chart data showing sales distribution.
     */
    fun getSalesPieChartData(): PieChartData {
        return PieChartData(
            title = "Sales by Category",
            segments = listOf(
                PieSegment("Electronics", 450f, Color(0xFF2196F3)),
                PieSegment("Clothing", 320f, Color(0xFF4CAF50)),
                PieSegment("Food", 280f, Color(0xFFFF9800)),
                PieSegment("Books", 150f, Color(0xFF9C27B0)),
                PieSegment("Others", 200f, Color(0xFFE91E63))
            )
        )
    }
    
    /**
     * Sample bar chart data showing monthly revenue.
     */
    fun getMonthlyRevenueBarChartData(): BarChartData {
        return BarChartData(
            title = "Monthly Revenue (in thousands)",
            bars = listOf(
                Bar("Jan", 120f, Color(0xFF2196F3)),
                Bar("Feb", 150f, Color(0xFF4CAF50)),
                Bar("Mar", 180f, Color(0xFFFF9800)),
                Bar("Apr", 140f, Color(0xFF9C27B0)),
                Bar("May", 200f, Color(0xFFE91E63)),
                Bar("Jun", 170f, Color(0xFF00BCD4))
            ),
            orientation = BarOrientation.VERTICAL
        )
    }
    
    /**
     * Sample horizontal bar chart data showing product ratings.
     */
    fun getProductRatingsBarChartData(): BarChartData {
        return BarChartData(
            title = "Product Ratings",
            bars = listOf(
                Bar("Product A", 4.5f, Color(0xFF4CAF50)),
                Bar("Product B", 3.8f, Color(0xFFFF9800)),
                Bar("Product C", 4.9f, Color(0xFF2196F3)),
                Bar("Product D", 4.2f, Color(0xFF9C27B0))
            ),
            maxValue = 5f,
            orientation = BarOrientation.HORIZONTAL
        )
    }
    
    /**
     * Sample line chart data showing user growth.
     */
    fun getUserGrowthLineChartData(): LineChartData {
        return LineChartData(
            title = "User Growth Over Time",
            lines = listOf(
                Line(
                    label = "Active Users",
                    points = listOf(
                        Point(0f, 100f),
                        Point(1f, 150f),
                        Point(2f, 180f),
                        Point(3f, 220f),
                        Point(4f, 280f),
                        Point(5f, 350f),
                        Point(6f, 420f)
                    ),
                    color = Color(0xFF2196F3),
                    strokeWidth = 4f
                ),
                Line(
                    label = "New Signups",
                    points = listOf(
                        Point(0f, 50f),
                        Point(1f, 80f),
                        Point(2f, 100f),
                        Point(3f, 130f),
                        Point(4f, 160f),
                        Point(5f, 200f),
                        Point(6f, 250f)
                    ),
                    color = Color(0xFF4CAF50),
                    strokeWidth = 4f
                )
            ),
            showPoints = true,
            showGrid = true
        )
    }
    
    /**
     * Sample calendar data showing important events.
     */
    fun getEventsCalendarData(): CalendarData {
        return CalendarData(
            title = "February 2026 Events",
            month = 2,
            year = 2026,
            events = listOf(
                CalendarEvent(5, "Team Meeting", Color(0xFF2196F3)),
                CalendarEvent(14, "Valentine's Day", Color(0xFFE91E63)),
                CalendarEvent(20, "Product Launch", Color(0xFF4CAF50)),
                CalendarEvent(25, "Conference", Color(0xFFFF9800))
            )
        )
    }
    
    /**
     * Sample dashboard data with multiple charts.
     */
    fun getDashboardData(): DashboardData {
        return DashboardData(
            title = "Analytics Dashboard",
            charts = listOf(
                DashboardChart(
                    chartData = getSalesPieChartData(),
                    config = ChartConfig.Default
                ),
                DashboardChart(
                    chartData = getMonthlyRevenueBarChartData(),
                    config = ChartConfig.Default
                ),
                DashboardChart(
                    chartData = getUserGrowthLineChartData(),
                    config = ChartConfig.Default
                ),
                DashboardChart(
                    chartData = getEventsCalendarData(),
                    config = ChartConfig.Default
                )
            )
        )
    }
}
