package com.xero.mcpews

import com.xero.mcpews.command.Command

/**
 * Called when a pending command is dropped because no response arrived within
 * [MCClient.requestTimeout] milliseconds.
 */
fun interface MCCommandTimeoutListener {
    fun onCommandTimeout(client: MCClient, command: Command)
}
