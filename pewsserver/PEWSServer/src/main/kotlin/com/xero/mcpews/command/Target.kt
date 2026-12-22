package com.xero.mcpews.command

import java.util.ArrayList

class Target private constructor() {
    private var mIsPlayerName: Boolean = false
    private var mBody: String? = null
    private val mCriteria: MutableList<Criterion> = ArrayList()

    fun addCriterion(key: String, value: String, isInvert: Boolean): Target {
        for (e in mCriteria) {
            if (e.key == key && !e.isInvert) return this
        }
        mCriteria.add(Criterion(key, value, isInvert))
        return this
    }

    override fun toString(): String {
          val builder = StringBuilder(mBody ?: "")
          if (!mIsPlayerName && mCriteria.isNotEmpty()) {
              builder.append("[")
              for ((index, e) in mCriteria.withIndex()) {
                  if (index > 0) builder.append(",")
                  builder.append(e.toString())
              }
              builder.append("]")
          }
        return builder.toString()
    }

    class Criterion(
        val key: String,
        val value: String,
        val isInvert: Boolean
    ) {
        override fun toString(): String {
            return key + "=" + (if (isInvert) "!" else "") + value
        }
    }

    companion object {
        @JvmStatic
        fun fromPlayerName(name: String?): Target {
            val target = Target()
            target.mIsPlayerName = true
            target.mBody = name
            return target
        }

        @JvmStatic
        fun fromSelector(name: String): Target {
            val target = Target()
            target.mBody = "@$name"
            return target
        }

        @JvmStatic
        fun allPlayers(): Target = fromSelector("a")

        @JvmStatic
        fun nearestPlayer(): Target = fromSelector("p")

        @JvmStatic
        fun randomPlayer(): Target = fromSelector("r")

        @JvmStatic
        fun self(): Target = fromSelector("s")

        @JvmStatic
        fun entities(): Target = fromSelector("e")
    }
}
