package com.xero.mcpews.internal

import java.util.concurrent.ConcurrentHashMap

/**
 * Shared id -> type registry used by CommandType and EventType.
 */
internal class TypeRegistry<T : Any> {
    private val types: MutableMap<String, T> = ConcurrentHashMap()

    fun register(id: String, type: T): T {
        types[id] = type
        return type
    }

    fun fromId(id: String): T? = types[id]
}
