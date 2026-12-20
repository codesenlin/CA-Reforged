package com.xero.mcpews.command

class Position {
    private var x: Float = 0f
    private var y: Float = 0f
    private var z: Float = 0f
    private var relX: Boolean = false
    private var relY: Boolean = false
    private var relZ: Boolean = false
    private var local: Boolean = false

    fun setAbsolute(x: Float, y: Float, z: Float): Position {
        this.x = x
        this.y = y
        this.z = z
        this.relX = false
        this.relY = false
        this.relZ = false
        this.local = false
        return this
    }

    fun setRelative(relX: Float, relY: Float, relZ: Float): Position {
        this.x = relX
        this.y = relY
        this.z = relZ
        this.relX = true
        this.relY = true
        this.relZ = true
        this.local = false
        return this
    }

    fun setLocal(relX: Float, relY: Float, relZ: Float): Position {
        this.x = relX
        this.y = relY
        this.z = relZ
        this.relX = false
        this.relY = false
        this.relZ = false
        this.local = true
        return this
    }

    fun setX(x: Float, isRelative: Boolean): Position {
        this.x = x
        this.relX = isRelative
        return this
    }

    fun setY(y: Float, isRelative: Boolean): Position {
        this.y = y
        this.relY = isRelative
        return this
    }

    fun setZ(z: Float, isRelative: Boolean): Position {
        this.z = z
        this.relZ = isRelative
        return this
    }

    override fun toString(): String {
        val builder = StringBuilder()
        if (local) {
            builder.append("^").append(x)
            builder.append(" ^").append(y)
            builder.append(" ^").append(z)
        } else {
            if (relX) {
                builder.append("~")
                if (x != 0f) builder.append(x)
            } else {
                builder.append(x)
            }
            builder.append(" ")
            if (relY) {
                builder.append("~")
                if (y != 0f) builder.append(y)
            } else {
                builder.append(y)
            }
            builder.append(" ")
            if (relZ) {
                builder.append("~")
                if (z != 0f) builder.append(z)
            } else {
                builder.append(z)
            }
        }
        return builder.toString()
    }

    companion object {
        @JvmStatic
        fun createAbsolute(x: Float, y: Float, z: Float): Position = Position().setAbsolute(x, y, z)

        @JvmStatic
        fun createRelative(relX: Float, relY: Float, relZ: Float): Position = Position().setRelative(relX, relY, relZ)

        @JvmStatic
        fun createLocal(relX: Float, relY: Float, relZ: Float): Position = Position().setLocal(relX, relY, relZ)
    }
}
