@file:JvmName("Main")

import com.xero.mcpews.MCClient
import com.xero.mcpews.MCEventReceiver
import com.xero.mcpews.MCError
import com.xero.mcpews.MCListener
import com.xero.mcpews.MCListenerFactory
import com.xero.mcpews.MCResponseReceiver
import com.xero.mcpews.WSServer
import com.xero.mcpews.command.Command
import com.xero.mcpews.command.FillCommand
import com.xero.mcpews.command.Position
import com.xero.mcpews.event.PlayerMessageEvent
import com.xero.mcpews.event.PlayerTravelledEvent
import org.java_websocket.WebSocket
import java.net.InetSocketAddress
import java.util.Scanner
import kotlin.system.exitProcess

private lateinit var scan: Scanner

// 演示程序接收任意控制台输入，仍需走兼容的字符串命令 API。
@Suppress("DEPRECATION")
fun main(args: Array<String>) {
    val s = WSServer(InetSocketAddress(12345), MyFactory())
    s.start()
    println("Server run on " + s.address)
    scan = Scanner(System.`in`)
    scan.useDelimiter("\n")
    val rec = object : MCResponseReceiver<Command.StringResponse> {
        override fun onReceiveResponse(client: MCClient, response: Command.StringResponse) {
            println(response.json.toString())
        }
    }
    while (true) {
        val a = scan.next()
        s.broadcastCommand(Command.StringCommand.create(a).responseTo(rec))
    }
}

class MyFactory : MCListenerFactory() {
    override fun create(conn: WebSocket): MCListener {
        return MyListener()
    }
}

class MyListener : MCListener, MCEventReceiver<PlayerMessageEvent>, MCResponseReceiver<FillCommand.Response> {
    override fun onCreate(client: MCClient) {
        println("Connected!")
        client.registerReceiver(PlayerMessageEvent.TYPE, this)
        client.registerReceiver(PlayerTravelledEvent.TYPE, object : MCEventReceiver<PlayerTravelledEvent> {
            override fun onReceiveEvent(client: MCClient, event: PlayerTravelledEvent) {
                println("Player travelled")
            }
        })
    }

    override fun onDestroy(client: MCClient) {
        println("Disconnected!")
        exitProcess(0)
    }

    override fun onError(client: MCClient, error: MCError) {
        println("Error! " + error.statusMessage + " (" + error.statusCode + ")")
    }

    override fun onException(client: MCClient, ex: Exception) {
        ex.printStackTrace()
    }

    override fun onReceiveEvent(client: MCClient, event: PlayerMessageEvent) {
        if (PlayerMessageEvent.MESSAGE_CHAT != event.messageType) return
        println("${event.sender}: ${event.message}")
        if (event.message == "close") {
            client.destroy()
        } else if (event.message == "fill") {
            client.sendCommand(
                FillCommand.createDefault(
                    Position.createRelative(0f, 0f, 0f),
                    Position.createRelative(3f, 3f, 3f),
                    "tnt"
                ).responseTo(this)
            )
        }
    }

    override fun onReceiveResponse(client: MCClient, response: FillCommand.Response) {
        print("${response.statusCode}:${response.statusMessage}")
    }
}
