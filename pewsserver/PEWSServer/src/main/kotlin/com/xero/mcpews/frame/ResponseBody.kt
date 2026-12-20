package com.xero.mcpews.frame

import com.google.gson.Gson
import com.google.gson.JsonElement

class ResponseBody : Body() {
    private var statusCode: Int = 0
    private var statusMessage: String? = null

    @Transient
    var originJson: JsonElement? = null
        private set

    override val purpose: Purpose
        get() = Purpose.COMMAND_RESPONSE

    companion object {
        @JvmStatic
        fun fromJson(json: JsonElement?, gson: Gson): ResponseBody {
            val body = ResponseBody()
            body.originJson = json
            return body
        }
    }
}
