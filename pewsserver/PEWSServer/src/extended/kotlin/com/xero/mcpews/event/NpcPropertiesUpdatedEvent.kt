package com.xero.mcpews.event

class NpcPropertiesUpdatedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("NpcPropertiesUpdated", NpcPropertiesUpdatedEvent::class.java)
    }
}
