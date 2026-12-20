package com.xero.mcpews.event

class UgcDownloadStartedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("UgcDownloadStarted", UgcDownloadStartedEvent::class.java)
    }
}
