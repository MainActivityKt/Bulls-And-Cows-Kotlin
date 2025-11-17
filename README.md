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

Stage implementation: [GameLog.kt](src/GameLog.kt)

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



