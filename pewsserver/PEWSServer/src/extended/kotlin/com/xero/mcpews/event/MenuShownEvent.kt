package com.xero.mcpews.event

class MenuShownEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("MenuShown", MenuShownEvent::class.java)
    }
}
