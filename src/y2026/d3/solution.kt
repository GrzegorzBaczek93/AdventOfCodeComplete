package y2026.d3

import utils.readInput
import utils.withStopwatch

fun solution() {
    val input = readInput(2026, 3)
//    withStopwatch { println(calculateSquaresRecursive(input)) }
    withStopwatch { println(calculateSquaresIterativePart1(input)) }
    withStopwatch { println(calculateSquaresIterativePart2(input)) }
}
