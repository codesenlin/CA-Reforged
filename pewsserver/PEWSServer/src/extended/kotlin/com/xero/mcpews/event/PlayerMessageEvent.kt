package com.xero.mcpews.event

import com.google.gson.annotations.SerializedName

class PlayerMessageEvent : BaseEvent() {
    @field:SerializedName("Message")
    var message: String? = null
        private set
    @field:SerializedName("Sender")
    var sender: String? = null
        private set
    @field:SerializedName("MessageType")
    var messageType: String? = null
        private set

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PlayerMessage", PlayerMessageEvent::class.java)

        const val MESSAGE_CHAT: String = "chat"
        const val MESSAGE_SAY: String = "say"
    }
}
