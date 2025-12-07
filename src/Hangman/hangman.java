package Hangman;

import java.util.Scanner;
import java.util.Random;

public class hangman {
    public static void main(String[] args) {
        String[] words = {"python", "java", "javascript", "kotlin"};
        Random random = new Random();
        String secretWord = words[random.nextInt(words.length)];

        StringBuilder hint = new StringBuilder(secretWord);
        for (int i = 2; i < secretWord.length(); i++) {
            hint.setCharAt(i, '-');
        }

        Scanner scanner = new Scanner(System.in);

        System.out.println("HANGMAN");
        System.out.print("Guess the word " + hint + ": > ");
        String guess = scanner.nextLine();

        if (guess.equals(secretWord)) {
            System.out.println("You survived!");
        } else {
            System.out.println("You lost!");
        }
    }
}
