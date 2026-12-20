package com.xero.mcpews.event

class ItemDroppedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ItemDropped", ItemDroppedEvent::class.java)
    }
}
