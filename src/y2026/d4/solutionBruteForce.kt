package y2026.d4

internal fun calculateBruteForce(input: List<String>): Int {
    return input.fold(0) { acc, line ->
        val patternLength = when {
            line.filterNot { it == '?' }.isEmpty() -> 1
            line.contains('?') -> line.finishAndReducePattern().length
            else -> line.reducePattern().length
        }
        acc + patternLength
    }
}

private fun String.finishAndReducePattern(): String {
    var currentBucket = listOf(this)
    val letters = this.filterNot { it == '?' }

    repeat(this.count { it == '?' }) {
        val newBucket = mutableListOf<String>()
        letters.forEach { char ->
            currentBucket.forEach { pattern ->
                newBucket += pattern.replaceFirst('?', char)
            }
        }
        currentBucket = newBucket
    }

    return currentBucket.map { it.reducePattern() }.minBy { it.length }
}

private fun String.reducePattern(): String {
    var stepSize = 1
    while (stepSize <= this.length) {
        var isCorrect = true
        val candidate = this.take(stepSize)
        var toVerify = this
        while (toVerify.isNotEmpty()) {
            if (candidate.startsWith(toVerify.take(stepSize))) {
                toVerify = toVerify.drop(stepSize)
            } else {
                isCorrect = false
                break
            }
        }
        if (isCorrect) {
            return candidate
        }
        stepSize += 1
    }
    return this
}