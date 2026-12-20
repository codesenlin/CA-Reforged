package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

/**
 * `time set` 命令，迁自 PEWS-API。
 */
class TimeSetCommand : Command() {
    var time: String? = null

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        time?.let { builder.append(it) }
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<TimeSetCommand>() {
        var time: Int = 0
    }

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("time set", TimeSetCommand::class.java)

        @JvmStatic
        fun create(time: String?): TimeSetCommand {
            val command = TimeSetCommand()
            command.time = time
            return command
        }
    }
}
