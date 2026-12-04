package y2026.d1

import utils.multiply
import utils.readInput
import utils.withStopwatch

fun solution() {
    val input = readInput(2026, 1)
    withStopwatch { println(calculate(input)) }
}

private fun calculate(input: List<String>): Int {
    val temporaryMap = mutableMapOf<String, Int>()

    input.forEach { itemId -> temporaryMap[itemId] = (temporaryMap[itemId] ?: 0) + 1 }

    return temporaryMap
        .map { (key, value) -> Pair(key, value) }
        .sortedBy { it.second }
        .take(3)
        .map { it.first.toInt() }
        .multiply()
}
