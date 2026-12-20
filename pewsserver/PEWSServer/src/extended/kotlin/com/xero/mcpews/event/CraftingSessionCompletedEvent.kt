package com.xero.mcpews.event

class CraftingSessionCompletedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("CraftingSessionCompleted", CraftingSessionCompletedEvent::class.java)
    }
}
