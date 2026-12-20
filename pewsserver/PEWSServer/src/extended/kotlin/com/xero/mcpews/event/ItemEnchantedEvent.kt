package com.xero.mcpews.event

class ItemEnchantedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ItemEnchanted", ItemEnchantedEvent::class.java)
    }
}
