package com.xero.mcpews.event

class PlayerTransformEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PlayerTransform", PlayerTransformEvent::class.java)
    }
}
