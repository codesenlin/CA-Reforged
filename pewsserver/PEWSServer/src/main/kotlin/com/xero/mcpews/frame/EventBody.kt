package com.xero.mcpews.frame

import com.google.gson.Gson
import com.google.gson.JsonElement
import com.xero.mcpews.event.Event
import com.xero.mcpews.event.EventType

class EventBody : Body() {
    var eventName: String? = null
        private set

    var properties: Event? = null
        private set

    override val purpose: Purpose
        get() = Purpose.EVENT

    companion object {
        @JvmStatic
        fun create(event: Event): EventBody {
            val body = EventBody()
            body.eventName = event.type.id
            body.properties = event
            return body
        }

        @JvmStatic
        fun fromJson(json: JsonElement, gson: Gson): EventBody {
            val obj = json.asJsonObject
            val body = EventBody()
            val eventName = obj.get("eventName").asString
            body.eventName = eventName
            val event = obj.get("properties")
            val type = EventType.fromId(eventName)
            if (type == null) {
                body.properties = Event.Raw.fromJson(eventName, event, gson)
            } else {
                val clazz = type.eventClass
                try {
                    val method = clazz.getMethod("fromJson", JsonElement::class.java, Gson::class.java)
                    body.properties = method.invoke(null, event, gson) as Event?
                } catch (ex: Exception) {
                    body.properties = gson.fromJson(event, clazz)
                }
            }
            val properties = body.properties
            if (properties != null) {
                val measurements = obj.get("measurements")
                if (measurements != null) properties.assignMeasurements(measurements)
            }
            return body
        }
    }
}
