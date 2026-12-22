package com.xero.mcpews.frame

import com.xero.mcpews.command.Command
import com.xero.mcpews.command.Origin

class CommandBody : Body() {
    private var version: Int = 0
    private var commandLine: String? = null
    private var origin: Origin? = null

    override val purpose: Purpose
        get() = Purpose.COMMAND_REQUEST

    companion object {
        @JvmStatic
        fun create(origin: Origin, commandLine: String): CommandBody {
            val body = CommandBody()
            body.version = 1
            body.commandLine = commandLine
            body.origin = origin
            return body
        }

        @JvmStatic
        fun create(origin: Origin, command: Command): CommandBody {
            val builder = StringBuilder()
            val name = command.type.id
            command.attachParams(builder)
            if (builder.isNotEmpty() && name.isNotEmpty()) {
                builder.insert(0, " ")
            }
            builder.insert(0, name)
            return create(origin, builder.toString())
        }

        @JvmStatic
        fun create(command: Command): CommandBody = create(Origin.PLAYER, command)
    }
}
