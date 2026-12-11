
import java.util.Scanner;
import java.util.Random;
public class WheelOfFortune {
static Scanner scanner = new Scanner(System.in);
static Random random = new Random();
public static void main(String[] args) {
    String[] words = {"QUEUE", "EPHEMERAL", "PETRICHOR", "FASTIDIOUS", "BISCUIT"};
    int randomIndex = random.nextInt(words.length);
    String secretWord = words[randomIndex];
    boolean[] revealed = new boolean [secretWord.length()];
    boolean[] guessedLetters = new boolean[26];
    int score = 0;
    int attempts = 6;
    System.out.println("///WHEEL OF FORTUNE///");
    System.out.println("Guess the hidden word!!");
    while (attempts>0 && !isWordRevealed(revealed)) {
        displayWord(secretWord, revealed);
        System.out.println("Score: " + score);
        System.out.println("Attempts left: " + attempts);
        System.out.println("Enter one letter: ");
        String guess = scanner.nextLine().trim().toUpperCase();
        if (guess.length() != 1 || guess.charAt(0) < 'A' || guess.charAt(0) > 'Z') {
            System.out.println("Invalid input! Enter letter A-Z");
            continue;
        }
        char letter = guess.charAt(0);
        if (guessedLetters[letter - 'A']) {
            System.out.println("You already guessed this letter!");
            continue;
        }
        guessedLetters[letter - 'A'] = true;
        boolean found = false;
        for (int i = 0; i < secretWord.length(); i++) {
            if (secretWord.charAt(i) == letter && !revealed[i]) {
                revealed[i] = true;
                score += 10;
                found = true;
            }
        }
        if (found) {
            System.out.println("Correct!");
        } else {
            attempts--;
            System.out.println("Wrong. Try again!");
        }
    }
        System.out.println("///Game over///");
        displayWord(secretWord, revealed);
        if (isWordRevealed(revealed)) {
            System.out.println("YOU GUESSED THE WORD!!");
        } else {
            System.out.println("You failed");
        }
        System.out.println("The word was : " + secretWord);
        System.out.println("Your final score : " + score );
    }
    public static void displayWord (String word, boolean[] revealed) {
        for ( int i = 0; i< word.length(); i++) {
            if (revealed[i]) {
                System.out.print(word.charAt(i) + " ");
            } else {
                System.out.print("_ ");
            }
        }
        System.out.println();
    }
public static boolean isWordRevealed(boolean[] revealed) {
        for ( int i = 0; i<revealed.length; i++) {
            if (!revealed[i] ) {
                return false;
            }
        }
        return true;
    }
}

