package com.xero.mcpews.event

class ItemSmeltedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ItemSmelted", ItemSmeltedEvent::class.java)
    }
}
