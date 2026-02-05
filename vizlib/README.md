# VizLib - Android Data Visualization Library

A clean, reusable Android library for data visualization built with Jetpack Compose and Kotlin, following MVVM architecture.

## Features

- 📊 **Multiple Chart Types**: Pie Chart, Bar Chart, Line Chart, Calendar View
- 🎨 **Customizable**: Full control over colors, sizes, animations, and styling
- 🏗️ **MVVM Architecture**: Clean separation of concerns with ViewModels
- 🔄 **Callback System**: Success/failure callbacks for robust error handling
- ✨ **Smooth Animations**: Built-in animations for all chart types
- 📱 **Compose-First**: Built entirely with Jetpack Compose
- 📚 **Well Documented**: Comprehensive KDoc comments on all public APIs
- 🚀 **No External Dependencies**: Custom Canvas-based charts, lightweight and fast

## Installation

### Add to your project

1. Include the library module in your `settings.gradle.kts`:
```kotlin
include(":vizlib")
```

2. Add dependency in your app's `build.gradle.kts`:
```kotlin
dependencies {
    implementation(project(":vizlib"))
}
```

## Quick Start

### 1. Initialize the Library (Optional)

```kotlin
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        VizLib.initialize(
            VizLibConfig(
                defaultChartConfig = ChartConfig.Default,
                enableDebugLogging = false
            )
        )
    }
}
```

### 2. Create Chart Data

```kotlin
// Pie Chart
val pieData = PieChartData(
    title = "Sales Distribution",
    segments = listOf(
        PieSegment("Electronics", 450f, Color.Blue),
        PieSegment("Clothing", 320f, Color.Green),
        PieSegment("Food", 280f, Color.Orange)
    )
)

// Bar Chart
val barData = BarChartData(
    title = "Monthly Revenue",
    bars = listOf(
        Bar("Jan", 120f, Color.Blue),
        Bar("Feb", 150f, Color.Green),
        Bar("Mar", 180f, Color.Orange)
    ),
    orientation = BarOrientation.VERTICAL
)

// Line Chart
val lineData = LineChartData(
    title = "User Growth",
    lines = listOf(
        Line(
            label = "Active Users",
            points = listOf(
                Point(0f, 100f),
                Point(1f, 150f),
                Point(2f, 200f)
            ),
            color = Color.Blue
        )
    ),
    showPoints = true,
    showGrid = true
)

// Calendar
val calendarData = CalendarData(
    title = "Events",
    month = 2,
    year = 2026,
    events = listOf(
        CalendarEvent(14, "Valentine's Day", Color.Red)
    )
)
```

### 3. Display Charts

```kotlin
@Composable
fun MyScreen() {
    Column {
        // Pie Chart
        PieChart(
            data = pieData,
            config = ChartConfig.Default,
            onSuccess = { message -> Log.d("Chart", message) },
            onError = { error -> Log.e("Chart", error.message) }
        )
        
        // Bar Chart
        BarChart(
            data = barData,
            config = ChartConfig.Default
        )
        
        // Line Chart
        LineChart(
            data = lineData,
            config = ChartConfig.Default
        )
        
        // Calendar View
        CalendarView(
            data = calendarData,
            config = ChartConfig.Default
        )
    }
}
```

### 4. Use Dashboard Screen

```kotlin
@Composable
fun MyDashboard() {
    val dashboardData = DashboardData(
        title = "Analytics Dashboard",
        charts = listOf(
            DashboardChart(pieData),
            DashboardChart(barData),
            DashboardChart(lineData)
        )
    )
    
    DashboardScreen(
        dashboardData = dashboardData,
        onSuccess = { message -> /* Handle success */ },
        onError = { error -> /* Handle error */ }
    )
}
```

## Configuration

### Chart Configuration

```kotlin
val customConfig = ChartConfig(
    showLegend = true,
    showLabels = true,
    animationEnabled = true,
    animationDuration = 1000,
    chartPadding = 16.dp,
    backgroundColor = Color.Transparent
)

// Use predefined configs
ChartConfig.Default    // Full featured
ChartConfig.Minimal    // No legend or labels
ChartConfig.Compact    // Optimized for small spaces
```

## Error Handling

All chart composables support success and error callbacks:

```kotlin
PieChart(
    data = pieData,
    onSuccess = { message ->
        // Chart loaded successfully
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    },
    onError = { error ->
        // Handle error
        when (error.code) {
            ErrorCode.EMPTY_DATA -> { /* Handle empty data */ }
            ErrorCode.INVALID_DATA -> { /* Handle invalid data */ }
            ErrorCode.RENDERING_ERROR -> { /* Handle rendering error */ }
            ErrorCode.CONFIGURATION_ERROR -> { /* Handle config error */ }
        }
        Toast.makeText(context, error.message, Toast.LENGTH_LONG).show()
    }
)
```

## Data Models

### PieChartData
- `segments: List<PieSegment>` - List of pie segments
- `title: String?` - Optional chart title

### BarChartData
- `bars: List<Bar>` - List of bars
- `title: String?` - Optional chart title
- `maxValue: Float?` - Optional max Y-axis value
- `orientation: BarOrientation` - VERTICAL or HORIZONTAL

### LineChartData
- `lines: List<Line>` - List of lines (supports multi-line)
- `title: String?` - Optional chart title
- `showPoints: Boolean` - Show data points
- `showGrid: Boolean` - Show grid lines

### CalendarData
- `events: List<CalendarEvent>` - List of events
- `title: String?` - Optional calendar title
- `month: Int` - Month (1-12)
- `year: Int` - Year

## Advanced Usage

### Custom Colors and Styling

```kotlin
val customPieData = PieChartData(
    segments = listOf(
        PieSegment("A", 30f, Color(0xFF2196F3)),
        PieSegment("B", 70f, Color(0xFF4CAF50))
    )
)
```

### Horizontal Bar Charts

```kotlin
val horizontalBars = BarChartData(
    bars = listOf(
        Bar("Product A", 4.5f, Color.Green),
        Bar("Product B", 3.8f, Color.Orange)
    ),
    maxValue = 5f,
    orientation = BarOrientation.HORIZONTAL
)
```

### Multi-Line Charts

```kotlin
val multiLineData = LineChartData(
    lines = listOf(
        Line("Series 1", points1, Color.Blue),
        Line("Series 2", points2, Color.Green)
    )
)
```

## Best Practices

1. **Avoid Context Leaks**: The library doesn't require Context - all composables are pure
2. **Data Validation**: Always validate your data before passing to charts
3. **Use Callbacks**: Implement error callbacks to handle edge cases gracefully
4. **Performance**: Use `ChartConfig.Minimal` for better performance in lists
5. **Animations**: Disable animations for better performance if needed

## Architecture

VizLib follows MVVM architecture:
- **Models**: Data classes for chart data (`ChartData.kt`)
- **Views**: Composable UI components (`ui/charts/`)
- **Callbacks**: Success/Error handling (`callbacks/`)
- **Configuration**: Centralized config management (`ChartConfig.kt`)

## License

This library is part of the MyApplication demo project.

## Version

Current version: 1.0.0

---

**Built with ❤️ using Jetpack Compose and Kotlin**
