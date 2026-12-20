package com.xero.mcpews.event

class StartClientEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("StartClient", StartClientEvent::class.java)
    }
}
