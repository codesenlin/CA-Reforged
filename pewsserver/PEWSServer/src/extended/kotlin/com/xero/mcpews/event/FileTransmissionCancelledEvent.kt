package com.xero.mcpews.event

class FileTransmissionCancelledEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("FileTransmissionCancelled", FileTransmissionCancelledEvent::class.java)
    }
}
