package com.xero.mcpews.event

class HardwareInfoEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("HardwareInfo", HardwareInfoEvent::class.java)
    }
}
