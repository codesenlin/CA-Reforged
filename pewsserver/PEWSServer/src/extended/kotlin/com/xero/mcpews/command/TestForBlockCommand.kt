package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement
import com.xero.mcpews.mcenum.BlockType

/**
 * `testforblock` 命令，迁自 PEWS-API。
 */
class TestForBlockCommand : Command() {
    var position: Position? = null
    var tileName: String? = null
    var dataValue: Int = 0

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        builder.append(position).append(PARAM_DELIMITER)
            .append(tileName).append(PARAM_DELIMITER)
            .append(dataValue)
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<TestForBlockCommand>() {
        var position: Position? = null
        var matches: Boolean = false
    }

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("testforblock", TestForBlockCommand::class.java)

        @JvmStatic
        fun create(position: Position?, block: BlockType?): TestForBlockCommand =
            create(position, block?.getName(), block?.getData() ?: 0)

        @JvmStatic
        fun create(position: Position?, tileName: String?, dataValue: Int = 0): TestForBlockCommand {
            val command = TestForBlockCommand()
            command.position = position
            command.tileName = tileName
            command.dataValue = dataValue
            return command
        }
    }
}
