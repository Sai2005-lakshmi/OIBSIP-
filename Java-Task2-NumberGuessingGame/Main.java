
import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int secretNumber;
        int guess;
        int attempts;
        int round = 1;
        int score = 0;
        String playAgain;

        System.out.println("================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("================================");

        do {
            secretNumber = random.nextInt(100) + 1;
            attempts = 0;
            int maxAttempts = 7;

            System.out.println("\nRound " + round);
            System.out.println("Guess a number between 1 and 100.");
            System.out.println("You have 7 attempts!");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number!");
                    sc.next();
                    continue;
                }

                guess = sc.nextInt();
                attempts++;

                if (guess < 1 || guess > 100) {
                    System.out.println("Enter a number between 1 and 100.");
                    attempts--;
                    continue;
                }

                if (guess > secretNumber) {
                    System.out.println("Too High!");
                }
                else if (guess < secretNumber) {
                    System.out.println("Too Low!");
                }
                else {
                    System.out.println("Correct! Congratulations!");
                    System.out.println("You guessed it in " + attempts + " attempts.");
                    score++;
                    break;
                }

                System.out.println("Attempts remaining: " +
                                   (maxAttempts - attempts));
            }

            if (attempts == maxAttempts && guess != secretNumber) {
                System.out.println("\nYou Lost!");
                System.out.println("The correct number was: " + secretNumber);
            }

            System.out.println("\nYour score: " + score);

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next();

            round++;

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\n================================");
        System.out.println("       THANK YOU FOR PLAYING!");
        System.out.println("       Total rounds: " + (round - 1));
        System.out.println("       Total wins: " + score);
        System.out.println("================================");

        sc.close();
    }
}
