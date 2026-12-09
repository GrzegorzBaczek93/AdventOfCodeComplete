package y2026.d4

internal fun calculateOptimal(input: List<String>): Int {
    return input.fold(0) { acc, line -> acc + line.calculate() }
}

private fun String.calculate(): Int {
    var step = 1
    while (step < length) {
        var breakStep = false
        var iteration = 0
        while (iteration < step) {
            var index = 0 + iteration
            var currentChar = this[index]
            index += step
            while (index < length) {
                if (this[index].matches(currentChar)) {
                    if (currentChar == '?') {
                        currentChar = this[index]
                    }
                } else {
                    breakStep = true
                    break
                }
                index += step
            }
            if (breakStep) {
                step += 1
                break
            }
            iteration += 1
        }
        if (breakStep.not()) {
            return step
        }
    }
    return step
}

private fun Char.matches(other: Char): Boolean {
    return when {
        this == '?' && other == '?' -> true
        this == '?' && other != '?' -> true
        this != '?' && other == '?' -> true
        else -> this == other
    }
}
