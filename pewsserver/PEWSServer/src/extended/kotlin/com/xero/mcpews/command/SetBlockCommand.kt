package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement
import com.xero.mcpews.mcenum.BlockType

/**
 * `setblock` 命令，迁自 PEWS-API，位置/参数使用 PEWSServer 的 [Position]。
 */
class SetBlockCommand : Command() {
    var position: Position? = null
    var tileName: String? = null
    var tileData: Int = 0
    var oldBlockHandling: String? = null

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        builder.append(position).append(PARAM_DELIMITER)
            .append(tileName).append(PARAM_DELIMITER)
            .append(tileData)
        oldBlockHandling?.let { builder.append(PARAM_DELIMITER).append(it) }
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    enum class OldBlockHandling {
        destroy, keep, replace
    }

    class Response : CommandResponse<SetBlockCommand>()

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("setblock", SetBlockCommand::class.java)

        @JvmStatic
        fun create(
            position: Position?,
            block: BlockType?,
            oldBlockHandling: String? = null
        ): SetBlockCommand = create(position, block?.getName(), block?.getData() ?: 0, oldBlockHandling)

        @JvmStatic
        fun create(
            position: Position?,
            tileName: String?,
            tileData: Int = 0,
            oldBlockHandling: String? = null
        ): SetBlockCommand {
            val command = SetBlockCommand()
            command.position = position
            command.tileName = tileName
            command.tileData = tileData
            command.oldBlockHandling = oldBlockHandling
            return command
        }
    }
}
