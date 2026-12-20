package com.xero.mcpews.frame

import com.xero.mcpews.event.EventType

class SubscribeBody : EventNameBody() {
    override val purpose: Purpose
        get() = Purpose.SUBSCRIBE

    companion object {
        @JvmStatic
        fun create(type: EventType): SubscribeBody = create(type.id)

        @JvmStatic
        fun create(type: String): SubscribeBody {
            val body = SubscribeBody()
            body.eventName = type
            return body
        }
    }
}
