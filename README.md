# Project: Hangman Game

![Game Image](images/hangman.jpeg)

## Prepared By: Akylbekova Aiturgan SCA-25A

## Contents
- Presentation
- Video
- Sources
- [Description](#description)
- [Algorithms](#algorithms)
- Screenshoot
- Test
- Conclution


### Presentation Link

Click [here](https://drive.google.com/file/d/1UAUPfWsFGq05U82GaJbe-Q0OvG65YSQC/view?usp=sharing) to open my presentation.

### Video link

Click [here](https://drive.google.com/file/d/1WwsvyuEsInRoNRXdevK6apfbuRn0dQ6S/view?usp=sharing) to open my video.

### Sourse

I use Cloud to explain two new function for me also some video in youtube.

### Description

This **project** is about Hangman Game.

This game is written with
>Java.

The computer picks a secret word, and the player has to guess it. In this version the words are **first names of characters** from movies and books (Harry Potter, The Hunger Games, Avengers, The Maze Runner and Twilight), so the goal is to guess the character's name.

**How to play**
1. Run the program and enter your name.
2. Type the name of a word file, for example `harry_potter.txt`.
3. The hidden word is shown with underscores, for example `_ _ _ _ _ _ _ _`.
4. Type one letter at a time:
   - **Correct letter:** it is shown in every place where it appears, you keep your hearts, and you get another turn.
   - **Wrong letter:** you lose one heart (♥).
5. You can also type the **whole word**. If it is right, you win at once. If it is wrong, you lose a heart.
6. If you type a number or a symbol, the game prints `Извините, такого нету` and you do not lose a heart.
7. You start with 6 hearts. You win when the whole word is revealed, and you lose when no hearts are left.

**Files**

| File | What it is |
|---|---|
| `Java.java` | The game (10 functions + `main`) |
| `harry_potter.txt`, `hunger_games.txt`, `avengers.txt`, `maze_runner.txt`, `twilight.txt` | Word lists, one name per line |

### Algorithms

### This is a code I learned first time

#### 1. Reading words from a file (`File`, `try / catch`, `ArrayList`)

```java
public static ArrayList<String> readWordsFromFile(String path) {
    ArrayList<String> words=new ArrayList<>();
    try {
        Scanner fileIn=new Scanner(new File(path));
        while (fileIn.hasNextLine()) {
            String line=fileIn.nextLine().trim().toLowerCase();
            boolean ok=line.length()>0;
            for (int i=0; i<line.length(); i++) {
                char c=line.charAt(i);
                if (c<'a' || c>'z') {
                    ok=false;
                }
            }
            if (ok) {
                words.add(line);
            }
        }
        fileIn.close();
    } catch (FileNotFoundException e) {
        System.out.println("Could not open file \"" + path + "\".");
    }
    return words;
}
```

**How it works**
- `new Scanner(new File(path))` is a `Scanner` that reads from a **file** instead of the keyboard.
- `ArrayList<String>` is a list that grows by itself. `add(x)` puts a new item at the end. I need it because I do not know in advance how many words are in the file.
- Each line is cleaned: `trim()` removes spaces at the edges and `toLowerCase()` makes all letters small.
- The `for` loop checks every character. If a character is not between `'a'` and `'z'`, the line is skipped (`ok=false`). This protects the game from empty lines, numbers and symbols.
- `try / catch` means: "try to read the file, and if the file does not exist, do not crash, run the `catch` part instead". Then the function returns an empty list and the program asks for the file name again.

#### 2. Choosing a random word (`Random`)

```java
public static String chooseRandomWord(ArrayList<String> words) {
    Random random=new Random();
    int index=random.nextInt(words.size());
    return words.get(index);
}
```

**How it works**
- `new Random()` creates a random number generator.
- `nextInt(n)` gives a random whole number from `0` to `n-1`. If the list has 24 words, the number is from 0 to 23, which is exactly a valid position in the list.
- `words.get(index)` takes the word at that position and returns it as the secret word.

#### 3. Showing lives as hearts (`\u2665`)

```java
public static void drawHearts(int lives) {
    String hearts="";
    for (int i=0; i<lives; i++) {
        hearts=hearts + "\u2665 ";
    }
    if (lives==0) {
        hearts="no hearts left";
    }
    System.out.println("Lives: " + hearts.trim());
}
```

**How it works**
- `\u2665` is the code of the heart symbol ♥. Writing the code instead of the symbol makes the program work on any computer.
- The `for` loop runs once for every life, so each life adds one heart to the text.
- When the player loses a life, the loop runs one time less, and one heart disappears.
- If `lives` is 0, the text `no hearts left` is shown.

## Screenshots
 
**The code in IntelliJ IDEA**
 
![Code in IntelliJ](images/screenshot_code.png)
 
**The game running in the Run window**
 
![Game running](images/screenshot_run.png)
 
### Tests
 
I tested the game by playing two full games with the file `maze_runner.txt` (21 words loaded). The game also loaded `harry_potter.txt` (24 words) correctly.
 
| # | What I tested | Input | Expected result | Result |
|---|---|---|---|---|
| 1 | Wrong letter | `n`, `t` | One heart is lost, the letter appears in `Wrong:` | Passed |
| 2 | Correct letter | `g`, `y`, `f`, `r` | Letter is revealed, hearts stay the same, player gets another turn | Passed |
| 3 | Numbers and symbols | `56`, `yhtg34`, `/.'`, `6`, `9` | Message `Wrong!!! Write letters!`, no heart is lost | Passed |
| 4 | Whole word guess (right) | `gally` | `YOU WIN!` | Passed |
| 5 | Repeated letter | `u`, `y` | Message `You already guessed`, no heart is lost | Passed |
| 6 | Losing the game | wrong letters until 0 hearts | `no hearts left`, `GAME OVER!` and the word `frypan` is shown | Passed |
| 7 | Play again | `y`, then `n` | New game starts, then final score and goodbye message | Passed |
 
<details>
<summary>Full console output of the test run (click to open)</summary>
 
```
================================
       WELCOME TO HANGMAN!
================================
Guess the hidden word letter by letter.
Good luck!
 
What's your name: Aiturgan
Hello, Aiturgan!
 
Word file (for example harry_potter.txt): maze_runner.txt
Loaded 21 words.
 
--- New game! The word has 5 letters. ---
Word:  _ _ _ _ _
Wrong: -
Lives: ♥ ♥ ♥ ♥ ♥ ♥
Guess a letter (or the whole word): n
Sorry, no 'n'. You lose a life.
 
Word:  _ _ _ _ _
Wrong: n
Lives: ♥ ♥ ♥ ♥ ♥
Guess a letter (or the whole word): 56
Wrong!!! Write letters!
 
Word:  _ _ _ _ _
Wrong: n
Lives: ♥ ♥ ♥ ♥ ♥
Guess a letter (or the whole word): yhtg34
Wrong!!! Write letters!
 
Word:  _ _ _ _ _
Wrong: n
Lives: ♥ ♥ ♥ ♥ ♥
Guess a letter (or the whole word): /.'
Wrong!!! Write letters!
 
Word:  _ _ _ _ _
Wrong: n
Lives: ♥ ♥ ♥ ♥ ♥
Guess a letter (or the whole word): t
Sorry, no 't'. You lose a life.
 
Word:  _ _ _ _ _
Wrong: n t
Lives: ♥ ♥ ♥ ♥
Guess a letter (or the whole word): g
Correct! 'g' appears 1 time(s). Take another turn.
 
Word:  g _ _ _ _
Wrong: n t
Lives: ♥ ♥ ♥ ♥
Guess a letter (or the whole word): gally
 
Word:  g a l l y
Wrong: n t
Lives: ♥ ♥ ♥ ♥
YOU WIN! The word was "gally".
Score: 1 win(s) in 1 game(s).
Play again? (y/n): y
 
--- New game! The word has 6 letters. ---
Word:  _ _ _ _ _ _
Wrong: -
Lives: ♥ ♥ ♥ ♥ ♥ ♥
Guess a letter (or the whole word): k
Sorry, no 'k'. You lose a life.
 
Word:  _ _ _ _ _ _
Wrong: k
Lives: ♥ ♥ ♥ ♥ ♥
Guess a letter (or the whole word): i
Sorry, no 'i'. You lose a life.
 
Word:  _ _ _ _ _ _
Wrong: i k
Lives: ♥ ♥ ♥ ♥
Guess a letter (or the whole word): u
Sorry, no 'u'. You lose a life.
 
Word:  _ _ _ _ _ _
Wrong: i k u
Lives: ♥ ♥ ♥
Guess a letter (or the whole word): y
Correct! 'y' appears 1 time(s). Take another turn.
 
Word:  _ _ y _ _ _
Wrong: i k u
Lives: ♥ ♥ ♥
Guess a letter (or the whole word): 6
Wrong!!! Write letters!
 
Word:  _ _ y _ _ _
Wrong: i k u
Lives: ♥ ♥ ♥
Guess a letter (or the whole word): f
Correct! 'f' appears 1 time(s). Take another turn.
 
Word:  f _ y _ _ _
Wrong: i k u
Lives: ♥ ♥ ♥
Guess a letter (or the whole word): l
Sorry, no 'l'. You lose a life.
 
Word:  f _ y _ _ _
Wrong: i k l u
Lives: ♥ ♥
Guess a letter (or the whole word): 9
Wrong!!! Write letters!
 
Word:  f _ y _ _ _
Wrong: i k l u
Lives: ♥ ♥
Guess a letter (or the whole word): u
You already guessed 'u'. Try another.
 
Word:  f _ y _ _ _
Wrong: i k l u
Lives: ♥ ♥
Guess a letter (or the whole word): y
You already guessed 'y'. Try another.
 
Word:  f _ y _ _ _
Wrong: i k l u
Lives: ♥ ♥
Guess a letter (or the whole word): t
Sorry, no 't'. You lose a life.
 
Word:  f _ y _ _ _
Wrong: i k l t u
Lives: ♥
Guess a letter (or the whole word): r
Correct! 'r' appears 1 time(s). Take another turn.
 
Word:  f r y _ _ _
Wrong: i k l t u
Lives: ♥
Guess a letter (or the whole word): d
Sorry, no 'd'. You lose a life.
 
Word:  f r y _ _ _
Wrong: d i k l t u
Lives: no hearts left
GAME OVER! The word was "frypan".
Score: 1 win(s) in 2 game(s).
Play again? (y/n): n
 
Thanks for playing, Aiturgan! Goodbye.
 
Process finished with exit code 0
```
 
</details>
 
### Conclusion
 
In this project I made a Hangman game in Java where the player guesses the first names of characters from famous movies and books. The game reads words from a text file, chooses a random word, shows lives as hearts, and works with single letters and with whole-word guesses.
 
**What I learned**
- How to split a program into small functions, where each function does one job.
- How to use arrays (`boolean[26]`), strings and `char` to track guessed letters.
- New things for me: reading a file with `Scanner` and `File`, `try / catch`, `ArrayList` and `Random`.
 
**Challenges**
- Remembering which letters were already guessed. I solved it with a `boolean` array where every letter has its own cell.
- Wrong input (numbers, symbols, a missing file). The game now shows a message and keeps working instead of crashing.
 
**Ideas for the future**
- Difficulty levels and a hint option.
- A high-score table saved to a file.
- More word lists, such as games, music or cities.
 
