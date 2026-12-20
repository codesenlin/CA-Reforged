package com.xero.mcpews.frame

class UnknownFrame(exception: Exception, json: String) : Frame() {
    @Transient
    val exception: Exception = exception

    @Transient
    val json: String = json

    override val purpose: Purpose?
        get() = null
}
