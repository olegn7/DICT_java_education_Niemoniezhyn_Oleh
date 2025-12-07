package Hangman;

import java.util.Scanner;
import java.util.Random;
import java.util.HashSet;

public class hangman {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("HANGMAN");
            String choice;
            while (true) {
                System.out.print("Type \"play\" to play the game, \"exit\" to quit: > ");
                choice = scanner.nextLine();
                if (choice.equals("play") || choice.equals("exit")) break;
            }

            if (choice.equals("exit")) break;

            String[] words = {"python", "java", "javascript", "kotlin"};
            Random random = new Random();
            String secretWord = words[random.nextInt(words.length)];

            StringBuilder hint = new StringBuilder(secretWord);
            for (int i = 2; i < secretWord.length(); i++) {
                hint.setCharAt(i, '-');
            }

            int attemptsLeft = 8;
            HashSet<Character> guessedLetters = new HashSet<>();

            while (attemptsLeft > 0 && hint.toString().contains("-")) {
                System.out.println(hint);
                System.out.print("Input a letter: > ");
                String input = scanner.nextLine();

                if (input.length() != 1) {
                    System.out.println("You should input a single letter");
                    continue;
                }

                char guess = input.charAt(0);

                if (!Character.isLowerCase(guess) || !Character.isLetter(guess)) {
                    System.out.println("Please enter a lowercase English letter");
                    continue;
                }

                if (guessedLetters.contains(guess)) {
                    System.out.println("You've already guessed this letter");
                    continue;
                }

                guessedLetters.add(guess);

                boolean found = false;
                for (int i = 0; i < secretWord.length(); i++) {
                    if (secretWord.charAt(i) == guess) {
                        hint.setCharAt(i, guess);
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("That letter doesn't appear in the word");
                    attemptsLeft--;
                }

                if (!hint.toString().contains("-")) {
                    System.out.println("You guessed the word " + secretWord + "!");
                    System.out.println("You survived!");
                    break;
                }
            }

            if (hint.toString().contains("-")) {
                System.out.println(hint);
                System.out.println("You lost!");
            }
        }
    }
}
