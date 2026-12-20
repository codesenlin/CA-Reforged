package com.xero.mcpews.event

class GameSessionCompleteEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("GameSessionComplete", GameSessionCompleteEvent::class.java)
    }
}
