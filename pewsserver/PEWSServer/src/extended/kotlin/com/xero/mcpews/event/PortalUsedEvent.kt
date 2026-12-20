package com.xero.mcpews.event

class PortalUsedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PortalUsed", PortalUsedEvent::class.java)
    }
}
