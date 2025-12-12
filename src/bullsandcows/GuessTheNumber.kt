package bullsandcows

import utils.Score
import utils.generateRandomNumber
import utils.isValid

fun startGame(secretNumber: String) {
    println("Okay, let's start a game!")
    var currentTurn = 1
    var input = ""
    while (input != secretNumber) {
        println("Turn $currentTurn:")
        input = readln()
        val score = getScore(input, secretNumber)
        printScore(score)
        currentTurn++
    }
    println("Congratulations! You guessed the secret code.")
}

fun getScore(input: String, secretNumber:String): Score {
    val score = Score()
    input.forEachIndexed { index, c ->
        if (c in secretNumber) {
            if (secretNumber[index] == c) {
                score.bulls ++
            } else {
                score.cows ++
            }
        }
    }
    return score
}

fun printScore(score: Score) {
    val grade = when {
        score.cows > 0 && score.bulls > 0 -> "${score.bulls} bulls and ${score.cows} cows"
        score.cows > 0 -> "${score.cows} cows"
        score.bulls > 0 -> "${score.bulls} bulls"
        else -> "None"
    }

    StringBuilder().apply {
        append("Grade: $grade")
        println(this)
    }
}

fun main() {
    println("Please, enter the secret code's length:")
    val length = readln().toInt()
    if (length.isValid()) {
        val secretNumberStr = generateRandomNumber(length)
        startGame(secretNumberStr)
    } else {
        println("Error: can't generate a secret number with a length of $length because there aren't enough unique digits.")
    }
}