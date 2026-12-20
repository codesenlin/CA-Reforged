package com.xero.mcpews.frame

/**
 * Common body shape for subscribe/unsubscribe frames.
 */
abstract class EventNameBody : Body() {
    protected var eventName: String? = null
}
