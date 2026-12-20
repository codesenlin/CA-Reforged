package com.xero.mcpews.event

class ChunkChangedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ChunkChanged", ChunkChangedEvent::class.java)
    }
}
