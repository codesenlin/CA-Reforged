package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

/**
 * `list` 命令，迁自 PEWS-API。
 */
class ListCommand : Command() {
    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {}

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<ListCommand>() {
        var currentPlayerCount: Int = 0
        var maxPlayerCount: Int = 0
        var players: String? = null
    }

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("list", ListCommand::class.java)
    }
}
