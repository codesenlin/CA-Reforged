package com.xero.mcpews.event

import com.google.gson.annotations.SerializedName

class PlayerTravelledEvent : BaseEvent() {
    @field:SerializedName("HasRelevantBuff")
    var hasRelevantBuff: Boolean = false
        private set
    @field:SerializedName("MobType")
    var mobType: Int = 0
        private set
    @field:SerializedName("TravelMethodType")
    var travelMethodType: Int = 0
        private set
    @field:SerializedName("WorldFeature")
    var worldFeature: Int = 0
        private set

    fun hasRelevantBuff(): Boolean = hasRelevantBuff

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PlayerTravelled", PlayerTravelledEvent::class.java)
    }
}
