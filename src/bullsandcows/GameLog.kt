package bullsandcows
private const val NEW_LINE = "\n"

fun main() {
    StringBuilder().apply {
        appendLine("The secret code is prepared: ****.")
        append(NEW_LINE)
        appendLine("Turn 1. Answer:${NEW_LINE}1234${NEW_LINE}Grade: None.")
        append("Turn 2. Answer:${NEW_LINE}9876${NEW_LINE}Grade: 4 bulls.${NEW_LINE}Congrats! The secret code is 9876.")
        print(this)
    }
}