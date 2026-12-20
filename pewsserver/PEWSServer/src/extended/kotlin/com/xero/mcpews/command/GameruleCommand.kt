package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

class GameruleCommand : Command() {
    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return null
    }

    class Response : CommandResponse<GameruleCommand>()

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("gamerule", GameruleCommand::class.java)
    }
}
