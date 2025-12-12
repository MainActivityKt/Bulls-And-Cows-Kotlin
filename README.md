# Bulls And Cows (Kotlin)

In this game, there are two players:<br> The first writes a secret 4-digit code using 
different digits, and the second has to guess it. At each turn,
the second player writes a 4-digit number that they think might be 
the correct answer.<br> Then, the first player grades that answer using
bulls and cows as a notation. If a digit in the given answer matches 
a digit and its position in the code, it's called a `bull`. If a given 
digit appears in the code but its position doesn't match, then it's called a 
`cow`.<br> The first player reveals how many bulls and cows there are.
Here is an example:

    The code is 4931.
    The answer is 1234.
    The grade is 1 bull and 2 cows.

Here, `3` is a bull, `1` and `4` are cows. <br>If all the digits are bulls, the secret code has been guessed and the game ends. 
If not, the game continues and the second player tries again.


## Stage 1/7: Game log

In this stage, our program simply prints out some predefined game logs.

Stage implementation: [GameLog.kt](src/bullsandcows/GameLog.kt)

Example:

    The secret code is prepared: ****.
    
    Turn 1. Answer:
    1234
    Grade: 1 cow.
    
    Turn 2. Answer:
    5678
    Grade: 1 cow.
    
    Turn 3. Answer:
    9012
    Grade: 1 bull and 1 cow.
    
    Turn 4. Answer:
    9087
    Grade: 1 bull and 1 cow.
    
    Turn 5. Answer:
    1087
    Grade: 1 cow.
    
    Turn 6. Answer:
    9205
    Grade: 3 bulls.
    
    Turn 7. Answer:
    9305
    Grade: 4 bulls.
    Congrats! The secret code is 9305.

## Stage 2/7: Grader

The program now creates a
4-digit secret code, and the player 
tries to guess it on the first try. The program gives a grade to evaluate how
accurate the player was.<br>
Just like before, a correctly guessed digit is a `cow`, and if its position is
also correct, then it is a `bull`. After the player tries to guess the secret code, the program grades the attempt and finishes the execution.

For example, if the secret code is `9305`, then:<br>
* The number `9305` contains `4 bulls and 0 cows` since all 4 digits are correct and their positions are correct as well. It's the only number that can contain 4 bulls, so it's also the secret code itself.
* The numbers `3059`, `3590`, `5930`, `5039` contain `0 bulls and 4 cows` since all 4 digits are correct but their positions don't match the positions in the secret code.

Stage implementation: [Grader.kt](src/bullsandcows/Grader.kt)

**Example 0:**

    > 1234
    Grade: 1 cow(s). The secret code is 9305.

**Example 1**

    > 9087
    Grade: 1 bull(s) and 1 cow(s). The secret code is 9305.

## Stage 3/7: Secret code

In this stage, the program generates a pseudo-random number of a given
length (the user input) with unique digits and prints it out. <br>If the length is greater than 10, the
program should print a message containing the word Error. The secret code may contain
any digits from 0 to 9 but only once. 

Stage implementation: [SecretCode.kt](src/bullsandcows/SecretCode.kt)

**Example 1**

    > 5
    The random secret number is 48379.

**Example 2**

    > 4
    The random secret number is 5213.

## Stage 4/7: Game time!

In this stage, the program:

* Asks for the length of the secret code, and generate the code of given length.
* Waits for the user input.
* Grades the guessing attempt in bulls and cows.
* If the secret code has been guessed, the program stops; otherwise, returns to the second step.

Stage implementation: [GuessTheNumber.kt](src/bullsandcows/GuessTheNumber.kt)

**Example:**

    Please, enter the secret code's length:
    > 4
    Okay, let's start a game!
    Turn 1:
    > 1234
    Grade: 1 bull and 1 cow
    Turn 2:
    > 7354
    Grade: 2 bulls and 1 cow
    Turn 3:
    > 9374
    Grade: 4 bulls
    Congratulations! You guessed the secret code.