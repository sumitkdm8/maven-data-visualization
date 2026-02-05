package io.github.sumitkdm8.datavisualization.callbacks

/**
 * Error codes for Data Visualization operations.
 *
 * @since 1.0.0
 */
enum class ErrorCode {
    /** Data provided is invalid or malformed (e.g. negative values in pie chart) */
    INVALID_DATA,
    
    /** No data provided or empty dataset */
    EMPTY_DATA,
    
    /** Error occurred during chart rendering */
    RENDERING_ERROR,
    
    /** Configuration parameters are invalid */
    CONFIGURATION_ERROR
}

/**
 * Represents an error that occurred in Data Visualization operations.
 *
 * @property code The error code indicating the type of error
 * @property message Human-readable error message
 * @property cause Optional underlying exception that caused this error
 *
 * @since 1.0.0
 */
data class ChartError(
    val code: ErrorCode,
    val message: String,
    val cause: Throwable? = null
)

/**
 * Callback interface for successful chart operations.
 *
 * Implement this interface to receive notifications when chart data
 * is successfully loaded and rendered.
 *
 * @since 1.0.0
 */
fun interface OnChartLoadSuccess {
    /**
     * Called when chart data is successfully loaded and rendered.
     *
     * @param message Success message with details
     */
    fun onSuccess(message: String)
}

/**
 * Callback interface for chart operation errors.
 *
 * Implement this interface to receive notifications when an error
 * occurs during chart loading or rendering.
 *
 * @since 1.0.0
 */
fun interface OnChartLoadError {
    /**
     * Called when an error occurs during chart operations.
     *
     * @param error The error details including code, message, and optional cause
     */
    fun onError(error: ChartError)
}
