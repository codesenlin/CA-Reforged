package com.xero.mcpews.event

class MultiplayerRoundEndEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("MultiplayerRoundEnd", MultiplayerRoundEndEvent::class.java)
    }
}
