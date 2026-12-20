package com.xero.mcpews.event

class ChunkUnloadedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ChunkUnloaded", ChunkUnloadedEvent::class.java)
    }
}
