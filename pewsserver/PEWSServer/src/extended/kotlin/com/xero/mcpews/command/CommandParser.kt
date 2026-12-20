package com.xero.mcpews.command

/**
 * 非反射的命令解析器，把 `/setblock ...` 这样的文本解析成 PEWSServer 的 typed [Command]。
 *
 * 只覆盖 PEWSServer 已经提供的命令；未知命令或参数不合法时返回 null。
 */
open class CommandParser {

    open fun parseCommand(input: String): Command? {
        val text = input.trim()
        if (!text.startsWith("/")) return null
        val tokens = splitCommandText(text.substring(1))
        if (tokens.isEmpty()) return null

        return try {
            when (tokens[0].lowercase()) {
                "setblock" -> parseSetBlock(tokens)
                "summon" -> parseSummon(tokens)
                "testforblock" -> parseTestForBlock(tokens)
                "execute" -> parseExecute(tokens)
                "time" -> parseTime(tokens)
                "list" -> if (tokens.size == 1) ListCommand() else null
                "listd" -> when (tokens.size) {
                    1 -> ListDetailCommand.create(null)
                    2 -> ListDetailCommand.create(tokens[1])
                    else -> null
                }
                "closewebsocket" -> if (tokens.size == 1) CloseWebSocketCommand() else null
                "say" -> if (tokens.size >= 2) SayCommand.create(joinMessage(tokens, 1)) else null
                "fill" -> parseFill(tokens)
                "enchant" -> parseEnchant(tokens)
                "agent" -> if (tokens.size >= 2) AgentCommand.create(joinMessage(tokens, 1)) else null
                else -> null
            }
        } catch (_: Exception) {
            null
        }
    }

    private fun parseSetBlock(tokens: List<String>): Command? {
        if (tokens.size < 5) return null
        val position = parsePosition(tokens, 1) ?: return null
        val tileName = tokens[4]
        var data = 0
        var handling: String? = null
        if (tokens.size > 5) {
            val maybeData = tokens[5].toIntOrNull()
            if (maybeData != null) {
                data = maybeData
                if (tokens.size > 6) handling = tokens[6]
            } else {
                handling = tokens[5]
            }
        }
        if (tokens.size > 7) return null
        return SetBlockCommand.create(position, tileName, data, handling)
    }

    private fun parseSummon(tokens: List<String>): Command? {
        if (tokens.size < 2) return null
        if (tokens.size == 2) return SummonCommand.create(tokens[1])
        if (tokens.size != 5) return null
        val position = parsePosition(tokens, 2) ?: return null
        return SummonCommand.create(tokens[1], position)
    }

    private fun parseTestForBlock(tokens: List<String>): Command? {
        if (tokens.size < 5 || tokens.size > 6) return null
        val position = parsePosition(tokens, 1) ?: return null
        val data = if (tokens.size == 6) tokens[5].toIntOrNull() ?: return null else 0
        return TestForBlockCommand.create(position, tokens[4], data)
    }

    private fun parseExecute(tokens: List<String>): Command? {
        if (tokens.size < 6) return null
        val target = parseTarget(tokens[1]) ?: return null
        val position = parsePosition(tokens, 2) ?: return null
        if (tokens[5].equals("detect", ignoreCase = true)) {
            if (tokens.size < 9) return null
            val data = tokens[7].toIntOrNull() ?: return null
            val rest = joinMessage(tokens, 8)
            if (rest.isEmpty()) return null
            return ExecuteCommand.createDetect(target, position, tokens[6], data, rest)
        }
        return ExecuteCommand.create(target, position, joinMessage(tokens, 5))
    }

    private fun parseTime(tokens: List<String>): Command? {
        if (tokens.size < 3) return null
        return when (tokens[1].lowercase()) {
            "set" -> TimeSetCommand.create(joinMessage(tokens, 2))
            "add" -> tokens[2].toIntOrNull()?.let { TimeAddCommand.create(it) }
            "query" -> TimeQueryCommand.create(joinMessage(tokens, 2))
            else -> null
        }
    }

    private fun parseFill(tokens: List<String>): Command? {
        if (tokens.size < 8) return null
        val from = parsePosition(tokens, 1) ?: return null
        val to = parsePosition(tokens, 4) ?: return null
        val tileName = tokens[7]
        var data = 0
        var handling: String? = null
        var index = 8
        if (index < tokens.size) {
            val maybeData = tokens[index].toIntOrNull()
            if (maybeData != null) {
                data = maybeData
                index++
            }
            if (index < tokens.size) {
                handling = tokens[index]
                index++
            }
        }
        if (index == tokens.size) {
            return if (handling == null) {
                FillCommand.createDefault(from, to, tileName, data)
            } else {
                FillCommand.createDefault(from, to, tileName, data, handling)
            }
        }
        if (handling.equals(FillCommand.HANDLING_REPLACE, ignoreCase = true) && index + 1 < tokens.size) {
            val replaceData = tokens[index + 1].toIntOrNull() ?: return null
            if (index + 2 != tokens.size) return null
            return FillCommand.createReplace(from, to, tileName, data, tokens[index], replaceData)
        }
        return null
    }

    private fun parseEnchant(tokens: List<String>): Command? {
        if (tokens.size < 3 || tokens.size > 4) return null
        val target = parseTarget(tokens[1]) ?: return null
        val level = if (tokens.size == 4) tokens[3].toIntOrNull() ?: return null else -1
        val id = tokens[2].toIntOrNull()
        return if (id != null) {
            EnchantCommand.create(target, id, level)
        } else {
            EnchantCommand.create(target, tokens[2], level)
        }
    }

    private fun parseTarget(token: String): Target? {
        if (!token.startsWith("@")) {
            return if (token.isEmpty()) null else Target.fromPlayerName(token)
        }
        val match = targetPattern.matchEntire(token) ?: return null
        val selector = match.groupValues[1]
        val target = Target.fromSelector(selector)
        val criteria = match.groupValues[2]
        if (criteria.isNotEmpty()) {
            for (part in criteria.split(",")) {
                val kv = part.trim()
                if (kv.isEmpty()) continue
                val eq = kv.indexOf('=')
                if (eq <= 0) continue
                val key = kv.substring(0, eq).trim()
                var value = kv.substring(eq + 1).trim()
                val invert = value.startsWith("!")
                if (invert) value = value.substring(1)
                target.addCriterion(key, value, invert)
            }
        }
        return target
    }

    private fun parsePosition(tokens: List<String>, start: Int): Position? {
        if (tokens.size < start + 3) return null
        val x = tokens[start]
        val y = tokens[start + 1]
        val z = tokens[start + 2]
        if (x.startsWith("^") || y.startsWith("^") || z.startsWith("^")) {
            if (!x.startsWith("^") || !y.startsWith("^") || !z.startsWith("^")) return null
            return Position.createLocal(
                x.substring(1).toFloatOrNull() ?: 0f,
                y.substring(1).toFloatOrNull() ?: 0f,
                z.substring(1).toFloatOrNull() ?: 0f
            )
        }
        val (px, rx) = parseCoordinate(x) ?: return null
        val (py, ry) = parseCoordinate(y) ?: return null
        val (pz, rz) = parseCoordinate(z) ?: return null
        return Position().setX(px, rx).setY(py, ry).setZ(pz, rz)
    }

    private fun parseCoordinate(token: String): Pair<Float, Boolean>? {
        if (token.startsWith("~")) {
            val rest = token.substring(1)
            if (rest.isEmpty()) return 0f to true
            val value = rest.toFloatOrNull() ?: return null
            return value to true
        }
        val value = token.toFloatOrNull() ?: return null
        return value to false
    }

    private fun joinMessage(tokens: List<String>, start: Int): String {
        val joined = tokens.subList(start, tokens.size).joinToString(" ")
        return if (joined.length >= 2 && joined.startsWith("\"") && joined.endsWith("\"")) {
            joined.substring(1, joined.length - 1)
        } else {
            joined
        }
    }

    /**
     * 按空白切分，但保留引号和方括号内的内容。
     */
    private fun splitCommandText(commandText: String): List<String> {
        val text = commandText.trim()
        if (text.isEmpty()) return emptyList()
        val parameters = ArrayList<String>()
        val current = StringBuilder()
        var inBrackets = 0
        var inQuotes = false
        for (i in text.indices) {
            val c = text[i]
            when (c) {
                '"' -> inQuotes = !inQuotes
                '[' -> inBrackets++
                ']' -> if (inBrackets > 0) inBrackets--
            }
            if (inBrackets == 0 && !inQuotes && c == ' ') {
                if (current.isNotEmpty()) {
                    parameters.add(current.toString())
                    current.setLength(0)
                }
            } else {
                current.append(c)
            }
        }
        if (current.isNotEmpty()) parameters.add(current.toString())
        return parameters
    }

    companion object {
        private val targetPattern = Regex("^@([aeprs])(?:\\[(.*)])?$")
    }
}
