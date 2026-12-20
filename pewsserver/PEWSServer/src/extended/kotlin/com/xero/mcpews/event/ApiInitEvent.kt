package com.xero.mcpews.event

class ApiInitEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ApiInit", ApiInitEvent::class.java)
    }
}
