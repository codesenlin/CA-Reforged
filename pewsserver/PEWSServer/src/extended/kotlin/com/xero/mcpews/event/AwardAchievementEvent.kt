package com.xero.mcpews.event

class AwardAchievementEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("AwardAchievement", AwardAchievementEvent::class.java)
    }
}
