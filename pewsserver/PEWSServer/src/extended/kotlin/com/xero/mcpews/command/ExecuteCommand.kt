package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement
import com.xero.mcpews.mcenum.BlockType

/**
 * `execute` 命令，迁自 PEWS-API。
 * 支持 `execute <target> <pos> <command>` 和 `execute <target> <pos> detect <block> <data> <command>`。
 */
class ExecuteCommand : Command() {
    var target: Target? = null
    var position: Position? = null
    var command: String? = null
    var detectBlock: String? = null
    var detectData: Int = 0
    var detect: Boolean = false

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        builder.append(target).append(PARAM_DELIMITER)
            .append(position).append(PARAM_DELIMITER)
        if (detect) {
            builder.append("detect").append(PARAM_DELIMITER)
                .append(detectBlock).append(PARAM_DELIMITER)
                .append(detectData).append(PARAM_DELIMITER)
        }
        builder.append(command)
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<ExecuteCommand>()

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("execute", ExecuteCommand::class.java)

        @JvmStatic
        fun create(
            target: Target?,
            position: Position?,
            command: String?
        ): ExecuteCommand {
            val cmd = ExecuteCommand()
            cmd.target = target
            cmd.position = position
            cmd.command = command
            return cmd
        }

        @JvmStatic
        fun createDetect(
            target: Target?,
            position: Position?,
            detectBlock: BlockType?,
            command: String?
        ): ExecuteCommand = createDetect(
            target,
            position,
            detectBlock?.getName(),
            detectBlock?.getData() ?: 0,
            command
        )

        @JvmStatic
        fun createDetect(
            target: Target?,
            position: Position?,
            detectBlock: String?,
            detectData: Int,
            command: String?
        ): ExecuteCommand {
            val cmd = ExecuteCommand()
            cmd.target = target
            cmd.position = position
            cmd.detect = true
            cmd.detectBlock = detectBlock
            cmd.detectData = detectData
            cmd.command = command
            return cmd
        }
    }
}
