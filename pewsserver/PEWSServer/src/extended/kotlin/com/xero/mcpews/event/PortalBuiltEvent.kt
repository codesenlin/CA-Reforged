package com.xero.mcpews.event

class PortalBuiltEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PortalBuilt", PortalBuiltEvent::class.java)
    }
}
