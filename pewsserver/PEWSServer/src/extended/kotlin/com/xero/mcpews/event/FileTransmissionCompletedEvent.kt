package com.xero.mcpews.event

class FileTransmissionCompletedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("FileTransmissionCompleted", FileTransmissionCompletedEvent::class.java)
    }
}
