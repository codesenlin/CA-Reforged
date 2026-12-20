package com.xero.mcpews.event

class AgentCommandEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("AgentCommand", AgentCommandEvent::class.java)
    }
}
