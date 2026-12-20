package com.xero.mcpews.event

class AppPausedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("AppPaused", AppPausedEvent::class.java)
    }
}
