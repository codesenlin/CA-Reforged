package com.xero.mcpews.event

class WorldGeneratedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("WorldGenerated", WorldGeneratedEvent::class.java)
    }
}
