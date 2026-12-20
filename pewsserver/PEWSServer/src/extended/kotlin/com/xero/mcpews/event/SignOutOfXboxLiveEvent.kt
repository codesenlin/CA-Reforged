package com.xero.mcpews.event

class SignOutOfXboxLiveEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("SignOutOfXboxLive", SignOutOfXboxLiveEvent::class.java)
    }
}
