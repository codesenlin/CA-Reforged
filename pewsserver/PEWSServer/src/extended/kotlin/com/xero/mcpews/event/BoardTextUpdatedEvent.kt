package com.xero.mcpews.event

class BoardTextUpdatedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("BoardTextUpdated", BoardTextUpdatedEvent::class.java)
    }
}
