package com.xero.mcpews.event

class AgentCreatedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("AgentCreated", AgentCreatedEvent::class.java)
    }
}
