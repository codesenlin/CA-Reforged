package com.xero.mcpews.frame

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonParser

open class Frame {
    var header: Header? = null
        private set
    var body: Body? = null
        private set

    open val purpose: Purpose?
        get() = header?.purpose

    fun toJson(): String = gson.toJson(this)

    companion object {
        private val gson: Gson = GsonBuilder().create()

        @JvmStatic
        fun fromJson(json: String): Frame {
            return try {
                val frame = Frame()
                val obj = JsonParser.parseString(json).asJsonObject
                frame.header = gson.fromJson(obj.get("header").asJsonObject, Header::class.java)
                if (frame.header == null) throw RuntimeException("Cannot find header.")
                val purpose = frame.header!!.purpose
                if (purpose == null) {
                    throw RuntimeException("Unknown body: " + frame.header!!.messagePurpose)
                }
                val bodyElement = obj.get("body")
                frame.body = when (purpose.bodyClass) {
                    ResponseBody::class.java -> ResponseBody.fromJson(bodyElement, gson)
                    EventBody::class.java -> EventBody.fromJson(bodyElement, gson)
                    else -> gson.fromJson(bodyElement, purpose.bodyClass)
                }
                frame
            } catch (e: Exception) {
                UnknownFrame(e, json)
            }
        }

        @JvmStatic
        fun fromBody(body: Body): Frame {
            val frame = Frame()
            frame.header = Header.create(body.purpose)
            frame.body = body
            return frame
        }
    }
}
