package com.xero.mcpews.event

class MultiplayerConnectionStateChangedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("MultiplayerConnectionStateChanged", MultiplayerConnectionStateChangedEvent::class.java)
    }
}
