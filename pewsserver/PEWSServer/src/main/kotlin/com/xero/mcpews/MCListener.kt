package com.xero.mcpews

/**
 * This interface is implemented by a listener to process
 * the connection between Minecraft client and WSServer.
 * @author ProjectXero
 */
interface MCListener {
    /**
     * Called after a new `MCListener` is created and bind to [client].
     *
     * Usually we register EventReceiver(s) and make preparations here.
     */
    fun onCreate(client: MCClient)

    /**
     * Called after the connection is closed.
     */
    fun onDestroy(client: MCClient)

    /**
     * Called when an error occurs in Minecraft client.
     */
    fun onError(client: MCClient, error: MCError)

    /**
     * Called when an exception occurs locally.
     */
    fun onException(client: MCClient, ex: Exception)
}
