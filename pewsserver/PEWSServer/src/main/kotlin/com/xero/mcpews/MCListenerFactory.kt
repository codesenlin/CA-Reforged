package com.xero.mcpews

import org.java_websocket.WebSocket

/**
 * A factory that creates listeners for the WSServer.
 * @author ProjectXero
 */
abstract class MCListenerFactory {
    /**
     * Create and return a new listener which will be bind to the connection [conn].
     * @param conn the connection between WSServer and Minecraft client
     * @return a new listener
     */
    abstract fun create(conn: WebSocket): MCListener?

    /**
     * Called when exceptions occurred during creating a listener.
     */
    open fun onException(ex: Exception) {}
}
