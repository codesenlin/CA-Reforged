package com.xero.mcpews.event

class PackImportStageEvent : BaseEvent() {
    //TODO: add members

    override val type: EventType
        get() = TYPE

    companion object {
        @JvmField
        val TYPE: EventType = EventType.registerEventType("PackImportStage", PackImportStageEvent::class.java)
    }
}
