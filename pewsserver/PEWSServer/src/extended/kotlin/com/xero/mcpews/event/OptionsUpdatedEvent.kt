package com.xero.mcpews.event

class OptionsUpdatedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("OptionsUpdated", OptionsUpdatedEvent::class.java)
    }
}
