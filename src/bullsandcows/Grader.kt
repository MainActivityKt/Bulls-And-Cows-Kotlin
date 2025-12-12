package bullsandcows

import utils.Score

const val SECRET_NUMBER = "3601"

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