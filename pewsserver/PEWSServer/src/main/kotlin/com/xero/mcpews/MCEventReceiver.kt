package com.xero.mcpews

import com.xero.mcpews.event.Event

/**
 * This interface is implemented by a Event Receiver that receives specified type of events.
 * @param <T> the specified type of event
 * @author ProjectXero
 */
interface MCEventReceiver<T : Event> {
    /**
     * Called after a Event was received.
     * @param client the caller client of this method
     * @param event the received event
     */
    fun onReceiveEvent(client: MCClient, event: T)

    companion object {
        /**
         * A event receiver which does nothing.
         */
        @JvmField
        val NULL: MCEventReceiver<Event> = object : MCEventReceiver<Event> {
            override fun onReceiveEvent(client: MCClient, event: Event) {}
        }
    }
}
