package com.xero.mcpews.event

class BlockBrokenEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("BlockBroken", BlockBrokenEvent::class.java)
    }
}
