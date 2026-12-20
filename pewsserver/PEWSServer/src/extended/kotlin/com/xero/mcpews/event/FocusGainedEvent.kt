package com.xero.mcpews.event

class FocusGainedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("FocusGained", FocusGainedEvent::class.java)
    }
}
