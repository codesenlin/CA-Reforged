package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

/**
 * `time add` 命令，迁自 PEWS-API。
 */
class TimeAddCommand : Command() {
    var amount: Int = 0

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        builder.append(amount)
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<TimeAddCommand>() {
        var time: Int = 0
    }

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("time add", TimeAddCommand::class.java)

        @JvmStatic
        fun create(amount: Int): TimeAddCommand {
            val command = TimeAddCommand()
            command.amount = amount
            return command
        }
    }
}
