package com.xero.mcpews.command

/**
 * This class represents a response of Command Execution.
 * @param <T> the type of executed command
 * @author ProjectXero
 */
open class CommandResponse<T : Command> {
    @Transient
    var source: T? = null
        set(value) {
            if (field != null) return
            field = value
        }

    var statusCode: Int = 0
        private set

    var statusMessage: String? = null
        private set
}
