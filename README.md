# 🎮 Stone Game – Number Guessing Game

## 📌 Project Description
Stone Game is a simple console-based number guessing game developed using Java. The program randomly generates a number between 0 and 1000, and the player has to guess the correct number.

After each guess, the game provides hints to help the player:
- **Too Low:** The guessed number is smaller than the random number.
- **Too High:** The guessed number is greater than the random number.
- **You Guessed It!:** The player has successfully guessed the correct number.

The game continues until the player guesses the correct number.

## 🛠️ Technologies Used
- Java
- Java Scanner Class
- Math.random() Method
- While Loop
- If-Else Conditional Statements

## ⚙️ How It Works
1. The program generates a random number between 0 and 999.
2. The player is asked to guess a number between 0 and 1000.
3. The program compares the player's guess with the generated number.
4. If the guess is too low or too high, the program displays a hint.
5. Once the correct number is guessed, the game displays a winning message and terminates.

## 💻 Sample Output

```text
Guess a number between 0 and 1000
500
Too low

Guess a number between 0 and 1000
750
Too high

Guess a number between 0 and 1000
625
You guessed it!
```

*Note: The sample output is illustrative. The random number changes every time the program runs.*

## ▶️ How to Run the Project

**Step 1:** Clone the repository.

```bash
git clone <your-repository-url>
```

**Step 2:** Navigate to the project directory.

**Step 3:** Compile the Java program.

```bash
javac stonegame.java
```

**Step 4:** Run the program.

```bash
java stonegame
```

## 🎯 Learning Outcomes
- Understanding random number generation in Java.
- Working with user input using the Scanner class.
- Implementing loops and conditional statements.
- Understanding comparison operators and logical flow.

## 👨‍💻 Author
Developed as a beginner-level Java programming project to practice fundamental programming concepts.
