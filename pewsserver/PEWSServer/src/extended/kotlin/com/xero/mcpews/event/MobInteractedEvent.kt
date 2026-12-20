package com.xero.mcpews.event

class MobInteractedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("MobInteracted", MobInteractedEvent::class.java)
    }
}
