package com.xero.mcpews.event

import com.xero.mcpews.internal.TypeRegistry

/**
 * This class represents a specific type of Event.
 * @author ProjectXero
 */
class EventType private constructor(
    val id: String,
    val eventClass: Class<out Event>
) {
    companion object {
        private val registry = TypeRegistry<EventType>()

        /**
         * Create and register a type of event.
         * @param id name of event
         * @param clazz class of event
         * @return type of event
         */
        @JvmStatic
        fun registerEventType(id: String, clazz: Class<out Event>): EventType =
            registry.register(id, EventType(id, clazz))

        /**
         * Return the type of event whose name is [id].
         */
        @JvmStatic
        fun fromId(id: String): EventType? = registry.fromId(id)
    }
}
