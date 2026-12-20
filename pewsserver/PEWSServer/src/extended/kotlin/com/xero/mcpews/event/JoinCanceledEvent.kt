package com.xero.mcpews.event

class JoinCanceledEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("JoinCanceled", JoinCanceledEvent::class.java)
    }
}
