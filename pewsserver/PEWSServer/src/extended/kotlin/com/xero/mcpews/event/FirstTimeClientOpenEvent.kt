package com.xero.mcpews.event

class FirstTimeClientOpenEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("FirstTimeClientOpen", FirstTimeClientOpenEvent::class.java)
    }
}
