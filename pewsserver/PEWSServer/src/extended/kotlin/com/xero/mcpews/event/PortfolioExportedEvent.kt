package com.xero.mcpews.event

class PortfolioExportedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PortfolioExported", PortfolioExportedEvent::class.java)
    }
}
