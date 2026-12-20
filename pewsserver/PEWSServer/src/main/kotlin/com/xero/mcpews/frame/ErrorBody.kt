package com.xero.mcpews.frame

import com.xero.mcpews.MCError

class ErrorBody : Body(), MCError {
    override var statusCode: Int = 0
        private set

    override var statusMessage: String? = null
        private set

    override val purpose: Purpose
        get() = Purpose.ERROR

    companion object {
        @JvmStatic
        fun create(statusCode: Int, statusMessage: String?): ErrorBody {
            val body = ErrorBody()
            body.statusCode = statusCode
            body.statusMessage = statusMessage
            return body
        }
    }
}
