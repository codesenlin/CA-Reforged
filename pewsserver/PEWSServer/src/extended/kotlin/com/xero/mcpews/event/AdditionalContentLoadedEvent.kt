package com.xero.mcpews.event

class AdditionalContentLoadedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("AdditionalContentLoaded", AdditionalContentLoadedEvent::class.java)
    }
}
