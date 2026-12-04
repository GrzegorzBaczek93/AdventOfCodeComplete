package y2026.d2

import utils.readInput
import utils.withStopwatch

private const val waypoints = "roygbv"

fun solution() {
    val input = readInput(2026, 2)
    withStopwatch { println(calculate(input.first())) }
    withStopwatch { println(calculateOrganized(input.first())) }
}

private fun calculateOrganized(input: String): Int {
    val counted = mutableMapOf<Char, Int>()
    input.forEach { char -> counted[char] = (counted[char] ?: 0) + 1 }
    val distSame = counted.values.fold(0) { acc, i -> acc + (i - 1) * waypoints.length }
    val distDiff = calculate(counted.keys.joinToString(separator = "").organised())
    return distSame + distDiff
}

private fun String.organised() = (waypoints.first() + waypoints.drop(1).reversed()).filter { this.contains(it) }

private fun calculate(input: String): Int {
    var position = 0
    var distance = 0

    input.forEach { next ->
        do {
            position = (position + 1) % waypoints.length
            distance += 1
        } while (next != waypoints[position])
    }

    return distance
}
