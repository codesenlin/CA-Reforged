package com.xero.mcpews.event

class PurchaseResolvedEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PurchaseResolved", PurchaseResolvedEvent::class.java)
    }
}
