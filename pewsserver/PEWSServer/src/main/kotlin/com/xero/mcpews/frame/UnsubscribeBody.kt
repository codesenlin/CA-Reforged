package com.xero.mcpews.frame

import com.xero.mcpews.event.EventType

class UnsubscribeBody : EventNameBody() {
    override val purpose: Purpose
        get() = Purpose.UNSUBSCRIBE

    companion object {
        @JvmStatic
        fun create(type: EventType): UnsubscribeBody = create(type.id)

        @JvmStatic
        fun create(type: String): UnsubscribeBody {
            val body = UnsubscribeBody()
            body.eventName = type
            return body
        }
    }
}
