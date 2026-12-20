package com.xero.mcpews.event

class HasNewContentEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("HasNewContent", HasNewContentEvent::class.java)
    }
}
