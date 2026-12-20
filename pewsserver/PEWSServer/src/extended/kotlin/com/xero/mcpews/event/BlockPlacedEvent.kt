package com.xero.mcpews.event

class BlockPlacedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("BlockPlaced", BlockPlacedEvent::class.java)
    }
}
