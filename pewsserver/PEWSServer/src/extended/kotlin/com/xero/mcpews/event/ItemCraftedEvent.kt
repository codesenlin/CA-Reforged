package com.xero.mcpews.event

class ItemCraftedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ItemCrafted", ItemCraftedEvent::class.java)
    }
}
