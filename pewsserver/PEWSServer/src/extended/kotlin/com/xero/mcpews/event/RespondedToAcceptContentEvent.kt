package com.xero.mcpews.event

class RespondedToAcceptContentEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("RespondedToAcceptContent", RespondedToAcceptContentEvent::class.java)
    }
}
