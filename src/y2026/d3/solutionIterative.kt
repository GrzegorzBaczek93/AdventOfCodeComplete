package y2026.d3

internal fun calculateSquaresIterativePart1(input: List<String>): Int {
    var count = 0
    val trees = parse(input)
    trees.forEach { (y, line) -> // for each bucket
        line.forEachIndexed { index, x -> // check each corner tree
            line.drop(index + 1).forEach { nextX -> // drop everything to the left
                trees[nextX - x + y]?.let { bottomLine -> // take bottom line
                    if (bottomLine.contains(x) && bottomLine.contains(nextX)) { // check if corners exists
                        count += 1
                    }
                }
            }
        }
    }
    return count
}

internal fun calculateSquaresIterativePart2(input: List<String>): Int {
    var count = 0
    val trees = parse(input)
    trees.entries.forEachIndexed { lineIndex, (y, line) -> // for each bucket
        line.forEach { x -> // check each corner tree
            trees.entries.drop(lineIndex).forEach { (otherY, otherLine) -> // check all lines to the bottom of current
                otherLine.forEach { nextX -> // check other corners
                    if (nextX > x) { // that are to the right of current
                        val diffX = nextX - x
                        val diffY = otherY - y

                        val cY = otherY + diffX
                        val cX = nextX - diffY
                        val cExist = trees[cY]?.contains(cX) ?: false

                        val dY = cY - diffY
                        val dX = cX - diffX
                        val dExist = trees[dY]?.contains(dX) ?: false

                        if (cExist && dExist) {
                            count += 1
                        }
                    }
                }
            }
        }
    }
    return count
}

private fun parse(input: List<String>): Map<Int, Set<Int>> {
    val result = mutableMapOf<Int, Set<Int>>()
    input.forEachIndexed { y, line ->
        line.forEachIndexed { x, c ->
            if (c == '#') {
                result[y] = (result[y] ?: setOf()) + x
            }
        }
    }
    return result
}
