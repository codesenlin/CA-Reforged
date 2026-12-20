package com.xero.mcpews.listeners

import com.xero.mcpews.MCClient
import com.xero.mcpews.MCEventReceiver
import com.xero.mcpews.MCError
import com.xero.mcpews.MCListener
import com.xero.mcpews.event.Event
import com.xero.mcpews.event.EventType
import java.util.logging.Level
import java.util.logging.Logger

/**
 * 调试用 MCListener：连接建立时订阅指定事件，并记录事件、错误和异常。
 *
 * 迁自 PEWS-API 的 DebugListener，按 PEWSServer 的每连接 MCListener 生命周期重写。
 */
open class DebugListener(
    private val logger: Logger = Logger.getLogger("com.xero.mcpews")
) : MCListener {
    private val events: MutableList<EventType> = ArrayList()

    open fun addEvent(event: EventType): DebugListener {
        if (!events.contains(event)) events.add(event)
        return this
    }

    override fun onCreate(client: MCClient) {
        for (event in events) {
            client.registerReceiver(event, object : MCEventReceiver<Event> {
                override fun onReceiveEvent(client: MCClient, event: Event) {
                    logger.log(
                        Level.FINE,
                        "Event from {0}: type={1}, measurements={2}, event={3}",
                        arrayOf<Any?>(
                            client.toString(),
                            event.type?.id,
                            event.measurements,
                            event
                        )
                    )
                }
            })
        }
        logger.info("Client connected: $client")
    }

    override fun onDestroy(client: MCClient) {
        logger.info("Client disconnected: $client")
    }

    override fun onError(client: MCClient, error: MCError) {
        logger.log(
            Level.WARNING,
            "Error from {0}: {1} {2}",
            arrayOf<Any?>(client.toString(), error.statusCode, error.statusMessage)
        )
    }

    override fun onException(client: MCClient, ex: Exception) {
        logger.log(Level.WARNING, "Exception from $client", ex)
    }
}
