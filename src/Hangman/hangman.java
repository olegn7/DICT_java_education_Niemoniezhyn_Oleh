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
        int attempts = 8;

        System.out.println("HANGMAN");
        while (attempts > 0 && hint.toString().contains("-")) {
            System.out.println(hint);
            System.out.print("Input a letter: > ");
            String input = scanner.nextLine();

            if (input.length() != 1) {
                System.out.println("Please input a single letter.");
                continue;
            }

            char guess = input.charAt(0);
            boolean found = false;

            for (int i = 0; i < secretWord.length(); i++) {
                if (secretWord.charAt(i) == guess) {
                    hint.setCharAt(i, guess);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("That letter doesn't appear in the word");
            }

            attempts--;
        }

        System.out.println(hint);
        if (!hint.toString().contains("-")) {
            System.out.println("You survived!");
        } else {
            System.out.println("Thanks for playing!");
            System.out.println("We'll see how well you did in the next stage");
        }
    }
}
