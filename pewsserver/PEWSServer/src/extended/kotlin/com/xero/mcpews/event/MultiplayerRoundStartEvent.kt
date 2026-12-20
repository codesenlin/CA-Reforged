package com.xero.mcpews.event

class MultiplayerRoundStartEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("MultiplayerRoundStart", MultiplayerRoundStartEvent::class.java)
    }
}
