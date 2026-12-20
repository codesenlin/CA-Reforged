package com.xero.mcpews.event

class ItemUsedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ItemUsed", ItemUsedEvent::class.java)
    }
}
