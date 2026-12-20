package com.xero.mcpews.event

class MascotCreatedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("MascotCreated", MascotCreatedEvent::class.java)
    }
}
