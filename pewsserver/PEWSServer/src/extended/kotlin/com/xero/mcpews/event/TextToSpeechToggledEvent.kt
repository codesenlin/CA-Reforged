package com.xero.mcpews.event

class TextToSpeechToggledEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("TextToSpeechToggled", TextToSpeechToggledEvent::class.java)
    }
}
