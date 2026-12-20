package com.xero.mcpews.event

class BossKilledEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("BossKilled", BossKilledEvent::class.java)
    }
}
