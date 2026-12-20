package com.xero.mcpews.event

class MobKilledEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("MobKilled", MobKilledEvent::class.java)
    }
}
