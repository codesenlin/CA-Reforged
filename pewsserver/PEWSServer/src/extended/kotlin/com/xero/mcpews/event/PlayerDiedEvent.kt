package com.xero.mcpews.event

class PlayerDiedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PlayerDied", PlayerDiedEvent::class.java)
    }
}
