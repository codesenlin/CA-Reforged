package com.xero.mcpews.event

class WorldUnloadedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("WorldUnloaded", WorldUnloadedEvent::class.java)
    }
}
