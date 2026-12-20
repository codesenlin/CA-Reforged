package com.xero.mcpews.event

class SignInToEduEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("SignInToEdu", SignInToEduEvent::class.java)
    }
}
