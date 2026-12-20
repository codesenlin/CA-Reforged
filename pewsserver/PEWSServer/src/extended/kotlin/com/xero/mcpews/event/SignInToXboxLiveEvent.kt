package com.xero.mcpews.event

class SignInToXboxLiveEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("SignInToXboxLive", SignInToXboxLiveEvent::class.java)
    }
}
