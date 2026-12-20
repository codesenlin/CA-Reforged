package com.xero.mcpews.event

class ConfigurationChangedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ConfigurationChanged", ConfigurationChangedEvent::class.java)
    }
}
