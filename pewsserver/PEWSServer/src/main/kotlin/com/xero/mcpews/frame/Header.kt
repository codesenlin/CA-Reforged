package com.xero.mcpews.frame

import java.util.UUID

class Header {
    var version: Int = 0
        private set

    var requestId: String? = null
        private set

    var messagePurpose: String? = null
        private set

    var messageType: String? = null
        private set

    val purpose: Purpose?
        get() = Purpose.fromString(messagePurpose)

    companion object {
        const val VERSION: Int = 1

        @JvmStatic
        fun create(purpose: Purpose): Header {
            val header = Header()
            header.version = VERSION
            header.requestId = UUID.randomUUID().toString()
            header.messagePurpose = purpose.purposeName
            header.messageType = "commandRequest"
            return header
        }
    }
}
