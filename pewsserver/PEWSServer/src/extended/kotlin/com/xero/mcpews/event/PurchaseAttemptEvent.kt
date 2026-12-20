package com.xero.mcpews.event

class PurchaseAttemptEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PurchaseAttempt", PurchaseAttemptEvent::class.java)
    }
}
