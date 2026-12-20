package com.xero.mcpews.event

class StartWorldEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("StartWorld", StartWorldEvent::class.java)
    }
}
