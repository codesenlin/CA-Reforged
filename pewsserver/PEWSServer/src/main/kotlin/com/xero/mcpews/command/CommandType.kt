package com.xero.mcpews.command

import com.xero.mcpews.internal.TypeRegistry

/**
 * This class represents a specific type of Command.
 * @author ProjectXero
 */
class CommandType private constructor(
    val id: String,
    val commandClass: Class<out Command>
) {
    companion object {
        private val registry = TypeRegistry<CommandType>()

        /**
         * Create and register a type of command.
         * @param id name of command
         * @param clazz class of command
         * @return type of command
         */
        @JvmStatic
        fun registerCommandType(id: String, clazz: Class<out Command>): CommandType =
            registry.register(id, CommandType(id, clazz))

        /**
         * Return the type of command whose name is [id].
         */
        @JvmStatic
        fun fromId(id: String): CommandType? = registry.fromId(id)
    }
}
