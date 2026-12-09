package y2026.d5

import utils.readInput
import utils.withStopwatch

private const val MAX_DEPTH = 3
private val memo = mutableSetOf<String>()

fun solution() {
    val input = readInput(2026, 5)
    withStopwatch { println(calculatePt1(input.first())) }
    withStopwatch { println(calculatePt2(input.first())) }
}

private fun calculatePt1(input: String): Long {
    return generateSolutions(1, emptyList(), input.parse())
        .mapNotNull { it.toLongOrNull() }
        .sum()
}

private fun calculatePt2(input: String): Long {
    return generateSolutions(current = "0", input.parse())
        .mapNotNull { it.toLongOrNull() }
        .sum()
}

private fun generateSolutions(depth: Int, combination: List<Token>, tokensPool: List<Token>): Set<String> {
    val usablePool =
        if (depth == 1) tokensPool.filter { it is Token.Number || it is Token.Operation.Rep } else tokensPool
    return if (depth >= MAX_DEPTH) {
        usablePool.map { token ->
            (combination + token).processTokens()
        }.toSet()
    } else {
        usablePool.flatMap { token ->
            generateSolutions(depth + 1, combination + token, tokensPool)
        }.plus(generateSolutions(MAX_DEPTH, combination, tokensPool)).toSet()
    }
}


private fun generateSolutions(current: String, tokensPool: List<Token>): Set<String> {
    if (memo.contains(current)) return setOf(current)
    memo += current
    val allowedTokens = when {
        current == "0" -> tokensPool.filter { it is Token.Number || it is Token.Operation.Rep }
        else -> tokensPool
    }
    return allowedTokens.flatMap { token ->
        val processed = current.process(token)
        if (current == processed) {
            setOf(current)
        } else {
            generateSolutions(processed, tokensPool)
        }
    }.toSet()
}

private fun List<Token>.processTokens(): String {
    return fold("0") { acc, token -> acc.process(token) }
}

private fun String.process(token: Token): String {
    return when (token) {
        is Token.Operation.Div -> {
            this.toInt(10).div(token.by).toString(10)
        }

        is Token.Operation.Mul -> {
            this.toInt(10).times(token.by).toString(10)
        }

        is Token.Operation.Rep -> {
            this.replace(token.old.digitToChar(), token.new.digitToChar())
        }

        Token.Operation.Oct -> {
            this.toInt(radix = 10).toString(8)
        }

        Token.Operation.Bksp -> {
            if (length == 1) {
                "0"
            } else {
                this.dropLast(1)
            }
        }

        is Token.Number -> {
            if (this == "0") {
                token.value.toString()
            } else {
                this + token.value
            }
        }
    }.let { result ->
        if (result.length > 4) this else result
    }
}

private fun String.parse(): List<Token> {
    return split(" ").map { raw -> raw.toToken() }
}

private fun String.toToken(): Token {
    return when {
        this == "[bksp]" -> Token.Operation.Bksp
        this == "[oct]" -> Token.Operation.Oct
        this.contains("->") -> {
            val (first, second) = this.split("->").map { part -> part.filter { char -> char.isDigit() }.toInt() }
            Token.Operation.Rep(old = first, new = second)
        }

        this.contains("/") -> {
            val number = this.filter { it.isDigit() }.toInt()
            Token.Operation.Div(by = number)
        }

        this.contains("*") -> {
            val number = this.filter { it.isDigit() }.toInt()
            Token.Operation.Mul(by = number)
        }

        else -> {
            val number = this.filter { it.isDigit() }.toInt()
            Token.Number(value = number)
        }
    }
}

private sealed interface Token {
    data class Number(val value: Int) : Token
    sealed interface Operation : Token {
        data class Mul(val by: Int) : Operation
        data class Div(val by: Int) : Operation
        data class Rep(val old: Int, val new: Int) : Operation
        data object Oct : Operation
        data object Bksp : Operation
    }
}
