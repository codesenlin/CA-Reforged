package com.xero.mcpews.event

class PlayerBouncedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PlayerBounced", PlayerBouncedEvent::class.java)
    }
}
