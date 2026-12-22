package com.xero.mcpews.frame

class UnknownFrame(@Transient val exception: Exception, @Transient val json: String) : Frame() {

    override val purpose: Purpose?
        get() = null
}
