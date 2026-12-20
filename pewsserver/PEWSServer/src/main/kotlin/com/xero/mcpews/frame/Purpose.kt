package com.xero.mcpews.frame

import java.util.concurrent.ConcurrentHashMap

enum class Purpose(val purposeName: String, val bodyClass: Class<out Body>) {
    COMMAND_RESPONSE("commandResponse", ResponseBody::class.java),
    COMMAND_REQUEST("commandRequest", CommandBody::class.java),
    ERROR("error", ErrorBody::class.java),
    EVENT("event", EventBody::class.java),
    SUBSCRIBE("subscribe", SubscribeBody::class.java),
    UNSUBSCRIBE("unsubscribe", UnsubscribeBody::class.java);

    companion object {
        private val mPurposeMap: MutableMap<String, Purpose> = ConcurrentHashMap()

        init {
            for (purpose in entries) {
                mPurposeMap[purpose.purposeName] = purpose
            }
        }

        @JvmStatic
        fun fromString(purposeName: String?): Purpose? = if (purposeName == null) null else mPurposeMap[purposeName]
    }
}
