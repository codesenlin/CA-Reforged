package com.xero.mcpews.command

/**
 * This class represent an origin able to execute command.
 * @author ProjectXero
 */
class Origin {
    private var type: String? = null

    companion object {
        /**
         * This is the default origin: Executor is currently connected client player.
         */
        @JvmField
        val PLAYER: Origin = get("player")

        @JvmStatic
        fun get(type: String?): Origin {
            val origin = Origin()
            origin.type = type
            return origin
        }
    }
}
