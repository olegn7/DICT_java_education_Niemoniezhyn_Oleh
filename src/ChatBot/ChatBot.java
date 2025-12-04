package ChatBot;

import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {
        String botName = "MyBot";
        int birthYear = 2025;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Hello! My name is " + botName + ".");
        System.out.println("I was created in " + birthYear + ".");
        System.out.println("Please, remind me your name.");
        String userName = scanner.nextLine();
        System.out.println("What a great name you have, " + userName + "!");
        System.out.println();

        System.out.println("Let me guess your age.");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");
        int rem3 = Integer.parseInt(scanner.nextLine());
        int rem5 = Integer.parseInt(scanner.nextLine());
        int rem7 = Integer.parseInt(scanner.nextLine());
        int age = (rem3 * 70 + rem5 * 21 + rem7 * 15) % 105;
        System.out.println("Your age is " + age + "; that's a good time to start programming!");
        System.out.println();

        System.out.println("Now I will prove to you that I can count to any number you want!");
        int userNumber = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i <= userNumber; i++) {
            System.out.println(i + "!");
        }
        System.out.println();

        System.out.println("Let's test your general knowledge.");
        System.out.println("How many stars are there on the flag of China?");
        System.out.println("1. Three");
        System.out.println("2. Four");
        System.out.println("3. Five");
        System.out.println("4. Six");


        int answer;
        while (true) {
            answer = Integer.parseInt(scanner.nextLine());
            if (answer == 2) {
                System.out.println("Correct!");
                break;
            } else {
                System.out.println("Please, try again.");
            }
        }

        System.out.println("Goodbye, have a nice day!");
    }
}
