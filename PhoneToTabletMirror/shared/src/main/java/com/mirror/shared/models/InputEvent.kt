package com.mirror.shared.models

/**
 * Represents touch, scroll, and key events from tablet to phone
 */
sealed class InputEvent {
    data class Touch(
        val action: Int,
        val x: Float,
        val y: Float,
        val timestamp: Long
    ) : InputEvent()
    
    data class Scroll(
        val x: Float,
        val y: Float,
        val scrollX: Float,
        val scrollY: Float,
        val timestamp: Long
    ) : InputEvent()
    
    data class Key(
        val action: Int,
        val keyCode: Int,
        val timestamp: Long
    ) : InputEvent()
}
