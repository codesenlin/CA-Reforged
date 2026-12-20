package com.xero.mcpews.event

import com.google.gson.annotations.SerializedName

class ScreenChangedEvent : BaseEvent() {
    @field:SerializedName("PreviousScreenName")
    var previousScreenName: String? = null
        private set
    @field:SerializedName("ScreenName")
    var screenName: String? = null
        private set
    @field:SerializedName("ScreenVersion")
    var screenVersion: String? = null
        private set
    @field:SerializedName("Seconds")
    var seconds: Float = 0f
        private set
    @field:SerializedName("TimeStamp")
    var timeStamp: Float = 0f
        private set

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("ScreenChanged", ScreenChangedEvent::class.java)
    }
}
