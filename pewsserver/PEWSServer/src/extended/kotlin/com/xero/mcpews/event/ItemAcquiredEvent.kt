package com.xero.mcpews.event

class ItemAcquiredEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ItemAcquired", ItemAcquiredEvent::class.java)
    }
}
