package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement

abstract class EnchantCommand : Command() {
    var player: String? = null
    var level: Int = 0

    fun setPlayer(player: Target) {
        this.player = player.toString()
    }

    override val type: CommandType
        get() = TYPE

    override fun attachParams(builder: StringBuilder) {
        builder.append(player).append(PARAM_DELIMITER)
            .append(getEnchantment())
        if (level >= 0) {
            builder.append(PARAM_DELIMITER)
                .append(level)
        }
    }

    override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>? {
        return gson.fromJson(json, Response::class.java)
    }

    abstract override val overload: String

    protected abstract fun getEnchantment(): String?

    class Response : CommandResponse<EnchantCommand>() {
        var playerNames: Array<String>? = null
            private set
        var noItemNames: Array<String>? = null
            private set
        var failedNames: Array<String>? = null
            private set
    }

    class ByNameOverload : EnchantCommand() {
        var enchantmentName: String? = null

        override fun getEnchantment(): String? = enchantmentName

        override val overload: String
            get() = "byName"

        companion object {
            @JvmStatic
            fun create(player: String?, enchantmentName: String?, level: Int): ByNameOverload {
                val command = ByNameOverload()
                command.player = player
                command.enchantmentName = enchantmentName
                command.level = level
                return command
            }
        }
    }

    class ByIdOverload : EnchantCommand() {
        var enchantmentId: Int = 0

        override fun getEnchantment(): String = enchantmentId.toString()

        override val overload: String
            get() = "byId"

        companion object {
            @JvmStatic
            fun create(player: String?, enchantmentId: Int, level: Int): ByIdOverload {
                val command = ByIdOverload()
                command.player = player
                command.enchantmentId = enchantmentId
                command.level = level
                return command
            }
        }
    }

    companion object {
        @JvmField
        val TYPE: CommandType = CommandType.registerCommandType("enchant", EnchantCommand::class.java)

        @JvmStatic
        fun create(player: Target, enchantmentName: String): ByNameOverload =
            create(player, enchantmentName, -1)

        @JvmStatic
        fun create(player: Target, enchantmentName: String, level: Int): ByNameOverload =
            ByNameOverload.create(player.toString(), enchantmentName, level)

        @JvmStatic
        fun create(player: Target, enchantmentId: Int, level: Int): ByIdOverload =
            ByIdOverload.create(player.toString(), enchantmentId, level)
    }
}
