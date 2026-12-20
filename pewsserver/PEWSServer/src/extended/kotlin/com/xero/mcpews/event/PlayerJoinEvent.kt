package com.xero.mcpews.event

class PlayerJoinEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PlayerJoin", PlayerJoinEvent::class.java)
    }
}
