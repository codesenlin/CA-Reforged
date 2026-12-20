package com.xero.mcpews.event

class PotionBrewedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PotionBrewed", PotionBrewedEvent::class.java)
    }
}
