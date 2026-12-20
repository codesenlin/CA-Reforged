package com.xero.mcpews.event

class AppResumedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("AppResumed", AppResumedEvent::class.java)
    }
}
