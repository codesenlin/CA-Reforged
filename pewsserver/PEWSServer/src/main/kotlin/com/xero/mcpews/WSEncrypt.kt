package com.xero.mcpews

import org.java_websocket.drafts.Draft
import org.java_websocket.drafts.Draft_6455
import org.java_websocket.enums.HandshakeState
import org.java_websocket.handshake.ClientHandshake
import org.java_websocket.handshake.ClientHandshakeBuilder
import org.java_websocket.handshake.HandshakeBuilder
import org.java_websocket.handshake.ServerHandshake
import org.java_websocket.handshake.ServerHandshakeBuilder

/**
 * PEWS 的 wsencrypt 握手协议：在标准 RFC 6455 之上要求
 * `Sec-WebSocket-Protocol: com.microsoft.minecraft.wsencrypt`。
 *
 * 迁自 PEWS-API 的 WSEncrypt。
 */
open class WSEncrypt : Draft_6455() {

    override fun acceptHandshakeAsServer(handshakedata: ClientHandshake): HandshakeState {
        if (super.acceptHandshakeAsServer(handshakedata) == HandshakeState.NOT_MATCHED) {
            return HandshakeState.NOT_MATCHED
        }
        if (!handshakedata.hasFieldValue("Sec-WebSocket-Protocol")) {
            return HandshakeState.NOT_MATCHED
        }
        return if (handshakedata.getFieldValue("Sec-WebSocket-Protocol")
                .equals(WSENCRYPT_PROTOCOL_NAME, ignoreCase = true)) {
            HandshakeState.MATCHED
        } else {
            HandshakeState.NOT_MATCHED
        }
    }

    override fun acceptHandshakeAsClient(
        request: ClientHandshake,
        response: ServerHandshake
    ): HandshakeState {
        if (super.acceptHandshakeAsClient(request, response) == HandshakeState.NOT_MATCHED) {
            return HandshakeState.NOT_MATCHED
        }
        if (!request.hasFieldValue("Sec-WebSocket-Protocol")) {
            return HandshakeState.NOT_MATCHED
        }
        return if (request.getFieldValue("Sec-WebSocket-Protocol")
                .equals(WSENCRYPT_PROTOCOL_NAME, ignoreCase = true)) {
            HandshakeState.MATCHED
        } else {
            HandshakeState.NOT_MATCHED
        }
    }

    override fun postProcessHandshakeRequestAsClient(
        request: ClientHandshakeBuilder
    ): ClientHandshakeBuilder {
        super.postProcessHandshakeRequestAsClient(request)
        request.put("Sec-WebSocket-Protocol", WSENCRYPT_PROTOCOL_NAME)
        return request
    }

    override fun postProcessHandshakeResponseAsServer(
        request: ClientHandshake,
        response: ServerHandshakeBuilder
    ): HandshakeBuilder {
        val result = super.postProcessHandshakeResponseAsServer(request, response)
        result.put("Sec-WebSocket-Protocol", WSENCRYPT_PROTOCOL_NAME)
        return result
    }

    override fun copyInstance(): Draft = WSEncrypt()

    companion object {
        const val WSENCRYPT_PROTOCOL_NAME: String = "com.microsoft.minecraft.wsencrypt"
    }
}
