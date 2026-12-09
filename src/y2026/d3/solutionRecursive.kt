package y2026.d3

import utils.points.Point2D
import utils.points.nextBottom
import utils.points.nextBottomLeft
import utils.points.nextBottomRight
import utils.points.nextLeft
import utils.points.nextRight
import utils.points.nextTop
import utils.points.nextTopLeft
import utils.points.nextTopRight


private val result = mutableSetOf<String>()
private val memo = mutableSetOf<String>()

internal fun calculateSquaresRecursive(input: List<String>): Int {
    val lastY = input.lastIndex
    val lastX = input.first().lastIndex
    checkSquare(
        input = input,
        a = Point2D(0, 0),
        b = Point2D(lastX, 0),
        c = Point2D(lastX, lastY),
        d = Point2D(0, lastY),
    )
    return result.size
}

private fun checkSquare(input: List<String>, a: Point2D, b: Point2D, c: Point2D, d: Point2D) {
    val key = a.toString() + b.toString() + c.toString() + d.toString()
    if (memo.contains(key)) return
    memo += key

    checkAllSquares(input, a, b, c, d)

    if (canBeDivided(a, b)) {
        checkSquare(input, a, b.nextLeft(), c.nextTopLeft(), d.nextTop())
        checkSquare(input, a.nextRight(), b, c.nextTop(), d.nextTopRight())
        checkSquare(input, a.nextBottomRight(), b.nextBottom(), c, d.nextRight())
        checkSquare(input, a.nextBottom(), b.nextBottomLeft(), c.nextLeft(), d)
    }
}

private fun checkAllSquares(input: List<String>, a: Point2D, b: Point2D, c: Point2D, d: Point2D) {
    var tempA = a
    var tempB = b
    var tempC = c
    var tempD = d

    while (tempA != b) {
        val key = tempA.toString() + tempB.toString() + tempC.toString() + tempD.toString()
        if (isSquare(input, tempA, tempB, tempC, tempD)) result += key

        tempA = tempA.nextRight()
        tempB = tempB.nextBottom()
        tempC = tempC.nextLeft()
        tempD = tempD.nextTop()
    }
}

private fun canBeDivided(a: Point2D, b: Point2D): Boolean {
    return a != b.nextLeft()
}

private fun isSquare(input: List<String>, a: Point2D, b: Point2D, c: Point2D, d: Point2D): Boolean {
    return isTree(input, a) && isTree(input, b) && isTree(input, c) && isTree(input, d)
}

private fun isTree(input: List<String>, p: Point2D): Boolean {
    return input[p.y][p.x] == '#'
}
