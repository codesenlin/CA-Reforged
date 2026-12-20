package com.xero.mcpews.event

class UgcDownloadCompletedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("UgcDownloadCompleted", UgcDownloadCompletedEvent::class.java)
    }
}
