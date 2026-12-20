package com.xero.ca.script

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.lang.reflect.Array as JavaArray

/**
 * 给 Kotlin/JS 侧用的 Java 互操作桥。
 *
 * 普通调用仍可直接走 Rhino 的 java.*；这里集中处理反射、动态类名、
 * 构造器和静态方法，避免 Kotlin/JS 代码到处写 js("new ...")。
 *
 * 参数统一用 JSON 数组传给 Java，避免 Rhino 对 Kotlin vararg / Array 的适配差异。
 */
class KotlinJsBridge(private val context: Context) {

    fun context(): Context = context

    fun classOf(className: String): Class<*> =
        Class.forName(className, false, context.classLoader)

    fun newArray(className: String, length: Int): Any {
        val component = primitiveType(className) ?: Class.forName(className, false, context.classLoader)
        return JavaArray.newInstance(component, length)
    }

    fun newInstance(className: String, argsJson: String?): Any? {
        val args = parseArgs(argsJson)
        val type = Class.forName(className, true, context.classLoader)
        val ctor = type.constructors.firstOrNull {
            it.parameterTypes.size == args.size && fits(it.parameterTypes, args)
        } ?: throw IllegalArgumentException("No constructor on $className for ${args.size} args")
        return ctor.newInstance(*convertArgs(ctor.parameterTypes, args))
    }

    fun callStatic(className: String, methodName: String, argsJson: String?): Any? {
        val args = parseArgs(argsJson)
        val type = Class.forName(className, true, context.classLoader)
        val method = type.methods.firstOrNull {
            it.name == methodName && it.parameterTypes.size == args.size && fits(it.parameterTypes, args)
        } ?: throw IllegalArgumentException("No method $className.$methodName for ${args.size} args")
        return method.invoke(null, *convertArgs(method.parameterTypes, args))
    }

    private fun parseArgs(argsJson: String?): List<Any?> {
        if (argsJson.isNullOrBlank()) return emptyList()
        val array = JSONArray(argsJson)
        return (0 until array.length()).map { i ->
            when (array.get(i)) {
                JSONObject.NULL -> null
                else -> array.get(i)
            }
        }
    }

    private fun fits(types: Array<Class<*>>, args: List<Any?>): Boolean =
        types.size == args.size && types.indices.all { convert(args[it], types[it]) != Unconvertible }

    private fun convertArgs(types: Array<Class<*>>, args: List<Any?>): Array<Any?> =
        Array(types.size) { i -> convert(args[i], types[i]).takeUnless { it === Unconvertible } ?: error("Cannot convert arg $i to ${types[i]}") }

    private fun convert(value: Any?, target: Class<*>): Any? {
        if (value == null) {
            return if (target.isPrimitive) primitiveDefault(target) else null
        }
        if (target.isInstance(value)) return value
        return when (target) {
            Int::class.java, Int::class.javaObjectType -> (value as? Number)?.toInt()
            Long::class.java, Long::class.javaObjectType -> (value as? Number)?.toLong()
            Short::class.java, Short::class.javaObjectType -> (value as? Number)?.toShort()
            Byte::class.java, Byte::class.javaObjectType -> (value as? Number)?.toByte()
            Double::class.java, Double::class.javaObjectType -> (value as? Number)?.toDouble()
            Float::class.java, Float::class.javaObjectType -> (value as? Number)?.toFloat()
            Boolean::class.java, Boolean::class.javaObjectType -> value as? Boolean
            Char::class.java, Char::class.javaObjectType -> (value as? String)?.firstOrNull()
            String::class.java -> value.toString()
            else -> Unconvertible
        } ?: Unconvertible
    }

    private fun primitiveDefault(type: Class<*>): Any = when (type) {
        Boolean::class.java -> false
        Char::class.java -> '\u0000'
        Byte::class.java -> 0.toByte()
        Short::class.java -> 0.toShort()
        Int::class.java -> 0
        Long::class.java -> 0L
        Float::class.java -> 0f
        Double::class.java -> 0.0
        else -> 0
    }

    private fun primitiveType(name: String): Class<*>? = when (name) {
        "boolean" -> java.lang.Boolean.TYPE
        "byte" -> java.lang.Byte.TYPE
        "char" -> Character.TYPE
        "short" -> java.lang.Short.TYPE
        "int" -> Integer.TYPE
        "long" -> java.lang.Long.TYPE
        "float" -> java.lang.Float.TYPE
        "double" -> java.lang.Double.TYPE
        else -> null
    }

    private object Unconvertible
}
