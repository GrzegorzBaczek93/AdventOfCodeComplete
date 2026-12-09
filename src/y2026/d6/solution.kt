package y2026.d6

import utils.readInput
import utils.withStopwatch

fun solution() {
    val input = readInput(2026, 6)
    withStopwatch { println(calculateMiddle(input)) }
}

private fun calculateMiddle(input: List<String>): Int {
    val connections = parse(input)
    val unmarkedNodes = connections.keys.toMutableList()
    val markedNodes = mutableMapOf<Int, Int>()
    var currentNodes = connections.filter { it.value.size == 2 }.map { it.key }.toSet()
    var counter = 0

    while (unmarkedNodes.isNotEmpty()) {
        val nextNodes = mutableSetOf<Int>()

        currentNodes.forEach { node ->
            unmarkedNodes.remove(node)

            if (markedNodes.containsKey(node).not()) {
                markedNodes[node] = counter
            }
            connections[node]?.forEach { otherNode ->
                if (unmarkedNodes.contains(otherNode)) {
                    nextNodes.add(otherNode)
                }
            }
        }
        currentNodes = nextNodes
        counter += 1
    }
    return markedNodes.maxBy { it.value }.key
}

private fun parse(input: List<String>): Map<Int, List<Int>> {
    val connections = mutableMapOf<Int, List<Int>>()

    fun addConnection(from: Int, to: Int) {
        connections[from] = (connections[from] ?: emptyList()) + to
    }

    input.forEach { line ->
        val (from, to) = line.split('-')
        val other = to.split(',').map { it.toInt() }

        other.forEach {
            addConnection(from.toInt(), it)
            addConnection(it, from.toInt())
        }
    }

    return connections
}
