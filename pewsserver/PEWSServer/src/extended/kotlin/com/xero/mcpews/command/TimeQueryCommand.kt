package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

/**
 * `time query` 命令，迁自 PEWS-API。
 */
class TimeQueryCommand : Command() {
    var timeType: String? = null

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        timeType?.let { builder.append(it) }
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<TimeQueryCommand>() {
        var time: Int = 0
    }

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("time query", TimeQueryCommand::class.java)

        @JvmStatic
        fun create(timeType: String?): TimeQueryCommand {
            val command = TimeQueryCommand()
            command.timeType = timeType
            return command
        }
    }
}
