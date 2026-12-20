package com.xero.mcpews

import com.xero.mcpews.command.Command
import com.xero.mcpews.command.Origin
import org.java_websocket.WebSocket
import org.java_websocket.drafts.Draft
import org.java_websocket.drafts.Draft_6455
import org.java_websocket.handshake.ClientHandshake
import org.java_websocket.server.WebSocketServer
import java.net.InetSocketAddress

/**
 * A WebSocket Server which can communicate to Minecraft clients,
 * enabling observing what happened in the Minecraft and executing
 * commands remotely.
 * @author ProjectXero
 */
open class WSServer(address: InetSocketAddress, factory: MCListenerFactory?) : WebSocketServer(address, DRAFTS) {
    private val mFactory: MCListenerFactory = factory
        ?: throw IllegalArgumentException("Factory cannot be null.")
    private val mClientMap: MutableMap<WebSocket, MCClient> = HashMap()
    private var mOnStartListener: Runnable? = null

    init {
        setConnectionLostTimeout(-1)
        setTcpNoDelay(true)
    }

    companion object {
        private val DRAFTS: List<Draft> = listOf(WSEncrypt(), Draft_6455())
    }

    override fun onOpen(conn: WebSocket, handshake: ClientHandshake) {
        mClientMap[conn] = MCClient(this, conn, mFactory)
    }

    override fun onClose(conn: WebSocket, code: Int, reason: String?, remote: Boolean) {
        val client = mClientMap.remove(conn)!!
        client.onDestroy()
    }

    override fun onMessage(conn: WebSocket, message: String) {
        val client = mClientMap[conn]
        if (client != null) {
            client.onMessage(message)
        }
    }

    override fun onError(conn: WebSocket?, ex: Exception) {
        val client = if (conn == null) null else mClientMap[conn]
        if (client != null) {
            client.onError(ex)
        } else {
            ex.printStackTrace()
        }
    }

    override fun onStart() {
        mOnStartListener?.run()
    }

    /**
     * @see WebSocketServer.start
     * @param callback Callback when server started.
     */
    fun start(callback: Runnable) {
        mOnStartListener = callback
    }

    /**
     * Returns all currently connected client(s).
     * This collection does not allow any modification e.g. removing a client.
     */
    val clients: Collection<MCClient>
        get() = mClientMap.values

    /**
     * Request all connected Minecraft clients to execute a command.
     * @param command text the text to send to the endpoints
     */
    fun broadcastCommand(command: Command) {
        for (client in clients) client.sendCommand(command)
    }

    /**
     * Request all connected Minecraft clients to execute a command.
     */
    fun broadcastCommand(origin: Origin, command: Command) {
        for (client in clients) client.sendCommand(origin, command)
    }

    /**
     * Request all connected Minecraft clients to execute a command.
     */
    fun broadcastCommand(origin: Origin, command: String) {
        for (client in clients) client.sendCommand(origin, command)
    }
}
