package com.xero.mcpews.event

class RegionalPopupEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("RegionalPopup", RegionalPopupEvent::class.java)
    }
}
