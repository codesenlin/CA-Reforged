package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

class SayCommand : Command() {
    var message: String? = null

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        builder.append(message)
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<SayCommand>() {
        var message: String? = null
            private set
    }

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("say", SayCommand::class.java)

        @JvmStatic
        fun create(message: String?): SayCommand {
            val command = SayCommand()
            command.message = message
            return command
        }
    }
}
