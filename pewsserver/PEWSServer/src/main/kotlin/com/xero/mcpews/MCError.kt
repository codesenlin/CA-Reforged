package com.xero.mcpews

/**
 * This class represents a error happened in remote Minecraft client.
 * @author ProjectXero
 */
interface MCError {
    /**
     * Return the status code of the error, from which we can know the type of error.
     */
    val statusCode: Int

    /**
     * Return the status message of the error.
     */
    val statusMessage: String?
}
