package com.xero.mcpews.command

class BlockPostion {
    private var x: Int = 0
    private var y: Int = 0
    private var z: Int = 0

    fun setPostion(x: Int, y: Int, z: Int): BlockPostion {
        this.x = x
        this.y = y
        this.z = z
        return this
    }

    fun setX(x: Int): BlockPostion {
        this.x = x
        return this
    }

    fun setY(y: Int): BlockPostion {
        this.y = y
        return this
    }

    fun setZ(z: Int): BlockPostion {
        this.z = z
        return this
    }

    override fun toString(): String {
        return "$x $y $z "
    }

    companion object {
        @JvmStatic
        fun create(x: Int, y: Int, z: Int): BlockPostion = BlockPostion().setPostion(x, y, z)
    }
}
