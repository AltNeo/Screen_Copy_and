package com.mirror.shared.utils

import timber.log.Timber
import java.util.concurrent.ConcurrentHashMap

/**
 * Tracks latency for various operations to profile performance
 */
class LatencyTracker {
    private val startTimes = ConcurrentHashMap<String, Long>()
    private val latencies = ConcurrentHashMap<String, MutableList<Long>>()
    
    fun start(operation: String) {
        startTimes[operation] = System.nanoTime()
    }
    
    fun end(operation: String) {
        val endTime = System.nanoTime()
        val startTime = startTimes.remove(operation) ?: return
        val latencyMs = (endTime - startTime) / 1_000_000
        
        latencies.getOrPut(operation) { mutableListOf() }.add(latencyMs)
        
        if (latencies[operation]!!.size >= 100) {
            logStats(operation)
            latencies[operation]!!.clear()
        }
    }
    
    private fun logStats(operation: String) {
        val times = latencies[operation] ?: return
        if (times.isEmpty()) return
        
        val avg = times.average()
        val min = times.minOrNull() ?: 0
        val max = times.maxOrNull() ?: 0
        
        Timber.d("[$operation] Avg: ${avg.toInt()}ms, Min: ${min}ms, Max: ${max}ms")
    }
    
    fun reset() {
        startTimes.clear()
        latencies.clear()
    }
}
