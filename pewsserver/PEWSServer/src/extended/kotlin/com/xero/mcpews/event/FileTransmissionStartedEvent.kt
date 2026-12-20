package com.xero.mcpews.event

class FileTransmissionStartedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("FileTransmissionStarted", FileTransmissionStartedEvent::class.java)
    }
}
