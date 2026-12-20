package com.xero.mcpews.event

class ChunkLoadedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ChunkLoaded", ChunkLoadedEvent::class.java)
    }
}
