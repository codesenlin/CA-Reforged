package com.xero.mcpews.event

class PerformanceMetricsEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PerformanceMetrics", PerformanceMetricsEvent::class.java)
    }
}
