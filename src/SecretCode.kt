import java.util.Stack

fun getRandomNumbersStack(): Stack<String> {
    val result = Stack<String>()
    System.nanoTime().toString().reversed().forEach {
        if (it.toString() !in result) result.add(it.toString())
    }
    return result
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

fun main() {
    val length = readln().toInt()
    if (length.isValid()) {
        println(generateRandomNumber(length).toInt())
    } else {
        println("Error: can't generate a secret number with a length of $length because there aren't enough unique digits.")
    }
}