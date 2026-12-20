package com.xero.mcpews.event

class JukeboxUsedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("JukeboxUsed", JukeboxUsedEvent::class.java)
    }
}
