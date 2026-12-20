package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

abstract class FillCommand : Command() {
    var from: Position? = null
    var to: Position? = null
    var tileName: String? = null
    var tileData: Int = 0
    open var oldBlockHandling: String? = null

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        builder.append(from!!.toString()).append(PARAM_DELIMITER)
            .append(to!!.toString()).append(PARAM_DELIMITER)
            .append(tileName).append(PARAM_DELIMITER)
            .append(tileData).append(PARAM_DELIMITER)
            .append(oldBlockHandling)
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    abstract override val overload: String

    class Response : CommandResponse<FillCommand>() {
        var blockName: String? = null
            private set
        var fillCount: Int = 0
            private set
    }

    class DefaultOverload : FillCommand() {
        override val overload: String
            get() = "default"

        companion object {
            @JvmStatic
            fun create(
                from: Position?,
                to: Position?,
                tileName: String?,
                tileData: Int,
                oldBlockHandling: String?
            ): DefaultOverload {
                val command = DefaultOverload()
                command.from = from
                command.to = to
                command.tileName = tileName
                command.tileData = tileData
                command.oldBlockHandling = oldBlockHandling
                return command
            }
        }
    }

    class ReplaceOverload : FillCommand() {
        var replaceTileName: String? = null
        var replaceDataValue: Int = 0

        override var oldBlockHandling: String?
            get() = "replace"
            set(value) {
                super.oldBlockHandling = value
            }

          override fun attachParams(builder: StringBuilder) {
              super.attachParams(builder)
              builder.append(PARAM_DELIMITER)
                  .append(replaceTileName).append(PARAM_DELIMITER)
                  .append(replaceDataValue)
          }

        override val overload: String
            get() = "replace"

        companion object {
            @JvmStatic
            fun create(
                from: Position?,
                to: Position?,
                tileName: String?,
                tileData: Int,
                replaceTileName: String?,
                replaceDataValue: Int
            ): ReplaceOverload {
                val command = ReplaceOverload()
                command.from = from
                command.to = to
                command.tileName = tileName
                command.tileData = tileData
                command.oldBlockHandling = HANDLING_REPLACE
                command.replaceTileName = replaceTileName
                command.replaceDataValue = replaceDataValue
                return command
            }
        }
    }

    companion object {
        const val HANDLING_DESTROY: String = "destroy"
        const val HANDLING_HOLLOW: String = "hollow"
        const val HANDLING_KEEP: String = "keep"
        const val HANDLING_OUTLINE: String = "outline"
        const val HANDLING_REPLACE: String = "replace"

        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("fill", FillCommand::class.java)

        @JvmStatic
        fun createDefault(from: Position, to: Position, tileName: String): DefaultOverload =
            createDefault(from, to, tileName, 0)

        @JvmStatic
        fun createDefault(from: Position, to: Position, tileName: String, tileData: Int): DefaultOverload =
            createDefault(from, to, tileName, tileData, "replace")

        @JvmStatic
        fun createDefault(
            from: Position,
            to: Position,
            tileName: String,
            tileData: Int,
            oldBlockHandling: String?
        ): DefaultOverload = DefaultOverload.create(from, to, tileName, tileData, oldBlockHandling)

        @JvmStatic
        fun createReplace(
            from: Position,
            to: Position,
            tileName: String,
            tileData: Int,
            replaceTileName: String?,
            replaceDataValue: Int
        ): ReplaceOverload =
            ReplaceOverload.create(from, to, tileName, tileData, replaceTileName, replaceDataValue)
    }
}
