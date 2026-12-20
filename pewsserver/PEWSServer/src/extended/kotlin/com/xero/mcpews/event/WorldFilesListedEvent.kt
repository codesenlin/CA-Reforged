package com.xero.mcpews.event

class WorldFilesListedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("WorldFilesListed", WorldFilesListedEvent::class.java)
    }
}
