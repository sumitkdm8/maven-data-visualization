# VizLib - Android Data Visualization Library

A clean, reusable Android library for data visualization built with Jetpack Compose and Kotlin, following MVVM architecture.

[![Platform](https://img.shields.io/badge/platform-Android-green.svg)](https://developer.android.com/studio)
[![Language](https://img.shields.io/badge/language-Kotlin-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue.svg)](LICENSE)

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

**Option 1: Using JitPack (Recommended for external projects)**

1.  Add the JitPack repository to your `settings.gradle.kts`:

    ```kotlin
    dependencyResolutionManagement {
        repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
        repositories {
            google()
            mavenCentral()
            maven { url = uri("https://jitpack.io") }
        }
    }
    ```

2.  Add the dependency in your module's `build.gradle.kts`:

    ```kotlin
    dependencies {
        implementation("com.github.sumitkdm8:maven-data-visualization:v1.0.0")
    }
    ```

**Option 2: Local Module (For development)**

1.  Include the library module in your `settings.gradle.kts`:

    ```kotlin
    include(":vizlib")
    ```

2.  Add dependency in your app's `build.gradle.kts`:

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
        DataVisualization.initialize(
            DataVisualizationConfig(
                defaultChartConfig = ChartConfig.Default,
                enableDebugLogging = false
            )
        )
    }
}
```

### 2. Create and Display Charts

```kotlin
@Composable
fun MyDashboard() {
    // Pie Chart Data
    val pieData = PieChartData(
        title = "Sales Distribution",
        segments = listOf(
            PieSegment("Electronics", 450f, Color.Blue),
            PieSegment("Clothing", 320f, Color.Green),
            PieSegment("Food", 280f, Color.Orange)
        )
    )

    // Render Chart
    PieChart(
        data = pieData,
        config = ChartConfig.Default,
        onSuccess = { message -> Log.d("Chart", message) },
        onError = { error -> Log.e("Chart", error.message) }
    )
}
```

## Chart Types

### Pie Chart
Displays proportional segments with customizable colors and built-in legends.

### Bar Chart
Supports both vertical and horizontal orientations. Perfect for comparing categorical data.

### Line Chart
Great for visualizing trends over time. Supports multiple lines, data points, and grid lines.

### Calendar View
A month-view calendar with event highlighting capabilities.

## Configuration

You can customize the appearance and behavior of charts using `ChartConfig`:

```kotlin
val customConfig = ChartConfig(
    showLegend = true,
    showLabels = true,
    animationEnabled = true,
    animationDuration = 1000,
    chartPadding = 16.dp,
    backgroundColor = Color.Transparent
)

// Supported Presets:
ChartConfig.Default    // Full featured
ChartConfig.Minimal    // No legend or labels
ChartConfig.Compact    // Optimized for small spaces
```

## Contributing

We welcome contributions! Please see [CONTRIBUTING.md](CONTRIBUTING.md) for details on how to get started.

## License

This project is licensed under the Apache License 2.0 - see the [LICENSE](LICENSE) file for details.
