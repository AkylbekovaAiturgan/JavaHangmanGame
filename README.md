# Project: Hangman Game

![Game Image](images/hangman.jpeg)

## Prepared By:

## Contents
- Presentation
- Video
- [Description](#description)
- [Algorithms](#algorithms)


### Presentation Link

Click [here](https://docs.google.com/presentation/d/1F4aJF5y3-fd8UbX_ygyM4bhsx8LkwT2Sm0K5TrfqFmU/edit?usp=sharing) to open my presentation.

### Video link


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
