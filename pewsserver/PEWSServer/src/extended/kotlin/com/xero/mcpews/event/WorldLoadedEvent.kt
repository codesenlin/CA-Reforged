package com.xero.mcpews.event

class WorldLoadedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("WorldLoaded", WorldLoadedEvent::class.java)
    }
}
