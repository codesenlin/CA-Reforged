package com.xero.mcpews.event

class VehicleExitedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("VehicleExited", VehicleExitedEvent::class.java)
    }
}
