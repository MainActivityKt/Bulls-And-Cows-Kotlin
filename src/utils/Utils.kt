package utils

import bullsandcows.SECRET_NUMBER
import bullsandcows.getRandomNumbersStack

data class Score(var cows: Int = 0, var bulls: Int = 0) {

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
fun Int.isValid() = this in 0..9

fun generateRandomNumber(length: Int): String {
    var randomNumbers = getRandomNumbersStack()
    val secretNumber = mutableSetOf<Int>()
    while (secretNumber.isEmpty()) {
        randomNumbers.pop().toInt().apply {
            if (this in 1L..9L) secretNumber.add(this)
        }
    }

    while (secretNumber.size != length) {
        secretNumber.add(randomNumbers.pop().toInt())
        if (randomNumbers.isEmpty()) {
            randomNumbers = getRandomNumbersStack()
        }
    }
    return secretNumber.joinToString("")

}