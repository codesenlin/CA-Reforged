package com.xero.mcpews.command

import com.google.gson.Gson
import com.google.gson.JsonElement
import com.xero.mcpews.MCCommandTimeoutListener
import com.xero.mcpews.MCResponseReceiver

/**
 * This class is the base class of every command.
 * @author ProjectXero
 */
abstract class Command {
    /**
     * Common parameter delimiter
     */
      private var mReceiver: MCResponseReceiver<*>? = null
      private var mTimeoutListener: MCCommandTimeoutListener? = null
      private var mTag: Any? = null

    /**
     * Return the response receiver bind to this command.
     */
    val responseReceiver: MCResponseReceiver<*>?
        get() = mReceiver

    /**
     * Set the response receiver to [receiver].
     * @return this Command object
     */
      fun responseTo(receiver: MCResponseReceiver<*>?): Command {
          mReceiver = receiver
          return this
      }

      /**
       * Listener notified if this command receives no response before the client timeout.
       */
      val timeoutListener: MCCommandTimeoutListener?
          get() = mTimeoutListener

      /**
       * Set a timeout listener for this command.
       */
      fun onTimeout(listener: MCCommandTimeoutListener?): Command {
          mTimeoutListener = listener
          return this
      }

    /**
     * Return the tag of this Command.
     */
    @Transient
    var tag: Any? = null

    /**
     * Return the type of this Command.
     */
    abstract val type: CommandType

    /**
     * Add parameters to [builder]. You can join your parameters with the delimiter [PARAM_DELIMITER].
     */
    abstract fun attachParams(builder: StringBuilder)

    /**
     * Deserialize the response of this command to a CommandResponse.
     * @param json the response data
     * @param gson a reusable GSON instance
     * @return the response instance
     */
    abstract fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*>?

    open val overload: String
        get() = "default"

    @Deprecated("Use an explicit command or a dedicated command class instead.")
    @Suppress("DEPRECATION")
    class StringCommand : Command() {
        @Transient
        var command: String? = null

        override val type: CommandType
            get() = TYPE

        override fun attachParams(builder: StringBuilder) {
            builder.append(command)
        }

        override fun deserializeResponse(json: JsonElement?, gson: Gson): CommandResponse<*> {
            return StringResponse.create(json)
        }

        companion object {
            private val TYPE: CommandType = CommandType.registerCommandType("", StringCommand::class.java)

            @JvmStatic
            fun create(command: String?): StringCommand {
                val cmd = StringCommand()
                cmd.command = command
                return cmd
            }
        }
    }

    @Deprecated("Use an explicit command response type instead.")
    @Suppress("DEPRECATION")
    class StringResponse : CommandResponse<StringCommand>() {
        @Transient
        var json: JsonElement? = null
            private set

        companion object {
            @JvmStatic
            fun create(json: JsonElement?): StringResponse {
                val response = StringResponse()
                response.json = json
                return response
            }
        }
    }

    companion object {
        /**
         * Common parameter delimiter
         */
        const val PARAM_DELIMITER: String = " "
    }
}
