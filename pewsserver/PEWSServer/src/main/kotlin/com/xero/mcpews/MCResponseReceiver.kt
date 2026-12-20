package com.xero.mcpews

import com.xero.mcpews.command.CommandResponse

/**
 * This interface is implemented by a Command Response Receiver that receives
 * the response of a command.
 * @param <T> the specified type of command
 * @author ProjectXero
 */
interface MCResponseReceiver<T : CommandResponse<*>> {
    /**
     * Called after a Command Response was received.
     * @param client the caller client of this method
     * @param response the received response
     */
    fun onReceiveResponse(client: MCClient, response: T)

    companion object {
        /**
         * A response receiver which does nothing.
         */
        @JvmField
        val NULL: MCResponseReceiver<CommandResponse<*>> = object : MCResponseReceiver<CommandResponse<*>> {
            override fun onReceiveResponse(client: MCClient, response: CommandResponse<*>) {}
        }
    }
}
