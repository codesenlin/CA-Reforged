package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

/**
 * `listd` 命令，迁自 PEWS-API。
 */
class ListDetailCommand : Command() {
    var details: String? = null

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        details?.let { builder.append(it) }
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<ListDetailCommand>() {
        var details: String? = null
        var currentPlayerCount: Int = 0
        var maxPlayerCount: Int = 0
        var players: String? = null
    }

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("listd", ListDetailCommand::class.java)

        @JvmStatic
        fun create(details: String? = null): ListDetailCommand {
            val command = ListDetailCommand()
            command.details = details
            return command
        }
    }
}
