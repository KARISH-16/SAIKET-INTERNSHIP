package Internship;
import java.util.Scanner;
import java.util.Random;
public class GuessNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int number = r.nextInt(100) + 1; // random number between 1 and 100
        int guess = 0;
        int tries = 0;

        System.out.println("Guess the number (between 1 and 100):");

        while (guess != number) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            tries++;

            if (guess > number) {
                System.out.println("Too high!");
            } else if (guess < number) {
                System.out.println("Too low!");
            } else {
                System.out.println("You got it!");
                System.out.println("It took you " + tries + " tries.");
            }
        }

        sc.close();
    }
}
