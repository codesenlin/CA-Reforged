package com.xero.mcpews.event

class LicenseCensusEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("LicenseCensus", LicenseCensusEvent::class.java)
    }
}
