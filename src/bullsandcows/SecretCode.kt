package bullsandcows

import utils.generateRandomNumber
import utils.isValid
import java.util.Stack

fun getRandomNumbersStack(): Stack<String> {
    val result = Stack<String>()
    System.nanoTime().toString().reversed().forEach {
        if (it.toString() !in result) result.add(it.toString())
    }
    return result
}

fun main() {
    val length = readln().toInt()
    if (length.isValid()) {
        println(generateRandomNumber(length).toInt())
    } else {
        println("Error: can't generate a secret number with a length of $length because there aren't enough unique digits.")
    }
}