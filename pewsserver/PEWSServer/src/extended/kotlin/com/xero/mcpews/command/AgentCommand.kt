package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

class AgentCommand : Command() {
    var params: String? = null

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        builder.append(params)
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<AgentCommand>() {
        var message: String? = null
            private set
    }

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("agent", AgentCommand::class.java)

        @JvmStatic
        fun create(params: String?): AgentCommand {
            val command = AgentCommand()
            command.params = params
            return command
        }
    }
}
