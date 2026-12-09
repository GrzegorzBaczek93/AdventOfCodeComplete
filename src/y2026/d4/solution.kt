package y2026.d4

import utils.readInput
import utils.withStopwatch

fun solution() {
    val input = readInput(2026, 4)
    withStopwatch { println(calculateBruteForce(input)) }
    withStopwatch { println(calculateOptimal(input)) }
    withStopwatch { println(calculateOptimal(listOf(input.joinToString(separator = "")))) }
}
