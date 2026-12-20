package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

/**
 * `closewebsocket` 命令，迁自 PEWS-API。
 */
class CloseWebSocketCommand : Command() {
    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {}

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<CloseWebSocketCommand>()

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("closewebsocket", CloseWebSocketCommand::class.java)
    }
}
