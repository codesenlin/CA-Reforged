package com.xero.mcpews.event

import com.google.gson.Gson
import com.google.gson.JsonElement

/**
 * This class is the base class of every event.
 * @author ProjectXero
 */
abstract class Event {
    /**
     * Return the EventType this Event is created by.
     */
    abstract val type: EventType

    @Transient
    private var mMeasurements: JsonElement? = null

    /**
     * Return the `measurements` part of this event, if present.
     */
    open val measurements: JsonElement?
        get() = mMeasurements

    /**
     * Assign the `measurements` part into this object.
     *
     * You can override this method to process `measurements` part.
     * @param json measurements part
     */
    open fun assignMeasurements(json: JsonElement?) {
        mMeasurements = json
    }

    /**
     * This class represents a Event which can be any type.
     *
     * It will be constructed after receive a event of unknown type.
     */
    class Raw : Event() {
        @Transient
        var eventName: String = ""
            private set

        @Transient
        var properties: JsonElement? = null
            private set

        override val type: EventType
            get() = throw RuntimeException("Raw event can be any type")

        companion object {
            /**
             * Construct a raw event from JSON data.
             * @param name name of this type of Event
             * @param json `properties` part of this event
             * @param gson a reusable GSON instance
             * @return new instance of raw event
             */
            @JvmStatic
            fun fromJson(name: String, json: JsonElement?, gson: Gson): Raw {
                val event = Raw()
                event.eventName = name
                event.properties = json
                return event
            }
        }
    }
}
