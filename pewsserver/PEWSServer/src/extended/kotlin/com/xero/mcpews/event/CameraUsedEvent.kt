package com.xero.mcpews.event

class CameraUsedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("CameraUsed", CameraUsedEvent::class.java)
    }
}
