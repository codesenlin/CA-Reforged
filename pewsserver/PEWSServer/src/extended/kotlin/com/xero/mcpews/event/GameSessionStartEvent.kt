package com.xero.mcpews.event

class GameSessionStartEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("GameSessionStart", GameSessionStartEvent::class.java)
    }
}
