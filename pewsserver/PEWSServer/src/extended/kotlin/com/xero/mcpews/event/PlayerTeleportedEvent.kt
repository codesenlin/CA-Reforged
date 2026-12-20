package com.xero.mcpews.event

class PlayerTeleportedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PlayerTeleported", PlayerTeleportedEvent::class.java)
    }
}
