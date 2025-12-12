
const val SECRET_NUMBER = "3601"

private data class Score(var cows: Int = 0, var bulls: Int = 0) {

    override fun toString(): String {
        val grade = when {
            cows > 1 && bulls > 1 -> "$bulls bull(s) and $cows cow(s)"
            cows > 1 -> "$cows cow(s)"
            bulls > 1 -> "$bulls bull(s)"
            else -> "None"
        }
        return "Grade: $grade. The secret code is $SECRET_NUMBER."
    }
}

private fun calculateScore(input: String): Score {
    val score = Score()
    input.forEachIndexed { index, c ->
        if (c in SECRET_NUMBER) {
            if (SECRET_NUMBER[index] == c) {
                score.bulls ++
            } else {
                score.cows ++
            }
        }
    }
    return score
}

fun main() {
    val input = readln()
    val score = calculateScore(input)
    println(score)
}