import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Set the word to guess
        String wordToGuess = "Hello";
        int maxTries = 6;
        char[] guessedWord = new char[wordToGuess.length()];

        for (int i = 0; i < guessedWord.length; i++) {
            guessedWord[i] = '_';
        }

        int tries = 0;

        System.out.println("Welcome to Hangman!");
        System.out.println("You have " + maxTries + " attempts to guess the word.");

        while (tries < maxTries) {
            System.out.println("Word to guess: " + new String(guessedWord));
            System.out.print("Enter a letter: ");
            char guess = scanner.next().charAt(0);

            boolean found = false;

            for (int i = 0; i < wordToGuess.length(); i++) {
                if (wordToGuess.charAt(i) == guess) {
                    guessedWord[i] = guess;
                    found = true;
                }
            }

            if (!found) {
                tries++;
                System.out.println("Incorrect guess. Tries left: " + (maxTries - tries));
            } else {
                System.out.println("Good guess!");
            }

            if (new String(guessedWord).equals(wordToGuess)) {
                System.out.println("Congratulations! You guessed the word: " + wordToGuess);
                break;
            }
        }

        if (tries == maxTries) {
            System.out.println("You've run out of tries. The word was: " + wordToGuess);
        }

        scanner.close();
    }
}
