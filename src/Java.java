import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class Java {
    static final int A=6;
    static final int B=1;
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        displayWelcome();
        String name=displayName(in);
        ArrayList<String> words=new ArrayList<>();
        while (words.size() == 0) {
            String path;
            if (args.length > 0) {
                path=args[0];
                args=new String[0];
            } else {
                System.out.print("Word file (for example harry_potter.txt): ");
                if (!in.hasNextLine()) {
                    return;
                }
                path=in.nextLine().trim();
            }
            words=readWordsFromFile(path);
            if (words.size() == 0) {
                System.out.println("No words found in \"" + path + "\". Try again.");
            }
        }
        System.out.println("Loaded " + words.size() + " words.");
        System.out.println();
        int wins=0;
        int games=0;
        String answer="y";
        while (answer.equals("y")) {
            String secret=chooseRandomWord(words);
            games++;
            if (playRound(in, secret)) {
                wins++;
            }
            System.out.println("Score: " + wins + " win(s) in " + games + " game(s).");
            System.out.print("Play again? (y/n): ");
            if (in.hasNextLine()) {
                answer=in.nextLine().trim().toLowerCase();
            } else {
                answer="n";
            }
            System.out.println();
        }
        System.out.println("Thanks for playing, " + name + "! Goodbye.");
    }
    public static void displayWelcome() {
        System.out.println("================================");
        System.out.println("       WELCOME TO HANGMAN!");
        System.out.println("================================");
        System.out.println("Guess the hidden word letter by letter.");
        System.out.println("Good luck!");
        System.out.println();
    }
    public static String displayName(Scanner in) {
        System.out.print("What's your name: ");
        String n="";
        if (in.hasNextLine()) {
            n=in.nextLine().trim();
        }
        if (n.equals("")) {
            n="Player";
        }
        System.out.println("Hello, " + n + "!");
        System.out.println();
        return n;
    }
    public static ArrayList<String> readWordsFromFile(String path) {
        ArrayList<String> words=new ArrayList<>();
        try {
            Scanner fileIn=new Scanner(new File(path));
            while (fileIn.hasNextLine()) {
                String line=fileIn.nextLine().trim().toLowerCase();
                boolean ok=line.length() > 0;
                for (int i=0; i < line.length(); i++) {
                    char c=line.charAt(i);
                    if (c < 'a' || c > 'z') {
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
    public static String chooseRandomWord(ArrayList<String> words) {
        Random random=new Random();
        int index=random.nextInt(words.size());
        return words.get(index);
    }
    public static String displayWord(String secret, boolean[] guessed) {
        String result="";
        for (int i=0; i < secret.length(); i++) {
            char c=secret.charAt(i);
            if (guessed[c - 'a']) {
                result=result + c + " ";
            } else {
                result=result + "_ ";
            }
        }
        return result.trim();
    }
    public static boolean isSolved(String secret, boolean[] guessed) {
        for (int i=0; i < secret.length(); i++) {
            char c=secret.charAt(i);
            if (!guessed[c - 'a']) {
                return false;
            }
        }
        return true;
    }
    public static void drawHearts(int lives) {
        String hearts="";
        for (int i=0; i < lives; i++) {
            hearts=hearts + "\u2665 ";
        }
        if (lives == 0) {
            hearts="no hearts left";
        }
        System.out.println("Lives: " + hearts.trim());
    }
    public static void printStatus(String secret, boolean[] guessed, int lives) {
        System.out.println("Word:  " + displayWord(secret, guessed));
        String wrong="";
        for (int i=0; i < 26; i++) {
            char letter=(char) ('a' + i);
            if (guessed[i] && secret.indexOf(letter) < 0) {
                wrong=wrong + letter + " ";
            }
        }
        if (wrong.equals("")) {
            wrong="-";
        }
        System.out.println("Wrong: " + wrong.trim());
        drawHearts(lives);
    }
    public static int handleLetter(char letter, String secret, boolean[] guessed) {
        if (guessed[letter - 'a']) {
            System.out.println("You already guessed '" + letter + "'. Try another.");
            return 0;
        }
        guessed[letter - 'a']=true;
        if (secret.indexOf(letter) >= 0) {
            int count=0;
            for (int i=0; i < secret.length(); i++) {
                if (secret.charAt(i) == letter) {
                    count++;
                }
            }
            System.out.println("Correct! '" + letter + "' appears " + count
                    + " time(s). Take another turn.");
            return 0;
        }
        System.out.println("Sorry, no '" + letter + "'. You lose a life.");
        return 1;
    }
    public static boolean playRound(Scanner in, String secret) {
        boolean[] guessed=new boolean[26];
        int lives=A;
        System.out.println("--- New game! The word has " + secret.length() + " letters. ---");
        while (lives > 0) {
            printStatus(secret, guessed, lives);
            if (isSolved(secret, guessed)) {
                System.out.println("YOU WIN! The word was \"" + secret + "\".");
                return true;
            }
            System.out.print("Guess a letter (or the whole word): ");
            if (!in.hasNextLine()) {
                return false;
            }
            String input=in.nextLine().trim().toLowerCase();
            boolean onlyLetters=input.length() > 0;
            for (int i=0; i < input.length(); i++) {
                char c=input.charAt(i);
                if (c < 'a' || c > 'z') {
                    onlyLetters=false;
                }
            }
            if (!onlyLetters) {
                System.out.println("Wrong!!! Write letters!");
            } else if (input.length() == 1) {
                lives=lives - handleLetter(input.charAt(0), secret, guessed);
            } else if (input.equals(secret)) {
                for (int i=0; i < secret.length(); i++) {
                    guessed[secret.charAt(i) - 'a']=true;
                }
            } else {
                lives=lives - B;
                System.out.println("\"" + input + "\" is not the word! You lose "
                        + B + " life.");
            }
            System.out.println();
        }
        printStatus(secret, guessed, 0);
        System.out.println("GAME OVER! The word was \"" + secret + "\".");
        return false;
    }
}