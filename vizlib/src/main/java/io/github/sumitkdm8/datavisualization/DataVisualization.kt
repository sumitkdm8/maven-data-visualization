package io.github.sumitkdm8.datavisualization

import io.github.sumitkdm8.datavisualization.models.ChartConfig

/**
 * Main entry point for the Data Visualization library.
 *
 * Initialize the library with custom configuration before using any chart components.
 *
 * Example usage:
 * ```kotlin
 * DataVisualization.initialize(
 *     DataVisualizationConfig(
 *         defaultChartConfig = ChartConfig.Default,
 *         enableDebugLogging = BuildConfig.DEBUG
 *     )
 * )
 * ```
 *
 * @since 1.0.0
 */
object DataVisualization {
    
    private var config: DataVisualizationConfig? = null
    
    /**
     * Initializes the library with the provided configuration.
     *
     * This method should be called once, typically in your Application class.
     *
     * @param config Configuration options for the library
     */
    fun initialize(config: DataVisualizationConfig) {
        this.config = config
        if (config.enableDebugLogging) {
            log("Data Visualization library initialized v${getVersion()}")
        }
    }
    
    /**
     * Gets the current library configuration.
     *
     * @return The current configuration, or default if not initialized
     */
    fun getConfig(): DataVisualizationConfig {
        return config ?: DataVisualizationConfig()
    }
    
    /**
     * Gets the library version.
     *
     * @return Version string in format MAJOR.MINOR.PATCH
     */
    fun getVersion(): String = "1.0.0"
    
    /**
     * Internal logging function.
     */
    private fun log(message: String) {
        println("[DataVisualization] $message")
    }
}

/**
 * Configuration options for the Data Visualization library.
 *
 * @property defaultChartConfig Default configuration applied to all charts
 * @property enableDebugLogging Enable debug logging for troubleshooting
 *
 * @since 1.0.0
 */
data class DataVisualizationConfig(
    val defaultChartConfig: ChartConfig = ChartConfig.Default,
    val enableDebugLogging: Boolean = false
)
