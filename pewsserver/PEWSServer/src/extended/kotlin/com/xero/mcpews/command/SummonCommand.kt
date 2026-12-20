package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement
import com.xero.mcpews.mcenum.EntityType

/**
 * `summon` 命令，迁自 PEWS-API。
 */
class SummonCommand : Command() {
    var entityType: String? = null
    var spawnPos: Position? = null

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        builder.append(entityType)
        spawnPos?.let { builder.append(PARAM_DELIMITER).append(it) }
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    class Response : CommandResponse<SummonCommand>() {
        var entityType: String? = null
        var spawnPos: Position? = null
        var wasSpawned: Boolean = false
    }

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("summon", SummonCommand::class.java)

        @JvmStatic
        fun create(entityType: EntityType?, spawnPos: Position? = null): SummonCommand =
            create(entityType?.getName(), spawnPos)

        @JvmStatic
        fun create(entityType: String?, spawnPos: Position? = null): SummonCommand {
            val command = SummonCommand()
            command.entityType = entityType
            command.spawnPos = spawnPos
            return command
        }
    }
}
