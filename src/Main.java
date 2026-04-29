import java.util.Scanner;
import java.util.Random;

public class Main {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int guess = 0;
        int attempts = 0;
        int min = 0;
        int max = 1000;

        System.out.print("What's the max number you'd like to go to? (0-1000) : ");
        max = scanner.nextInt();
        System.out.printf("Okay, I have randomly generated a number from 0 - %d \n", max);

        int num = random.nextInt(min, max);
        boolean correct = guess == num;


        do {
            System.out.println("Enter a guess: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess > num) {
                System.out.println("Lower! Try again.");
            } else if (guess < num) {
                System.out.println("Higher! Try again.");
            } else if (num > 1000 || num < 0) {
                System.out.println("Enter a number from 0 - 100");
            } else if (num == guess) {
                System.out.println("CORRECT! The number was " + num);
                System.out.println("# of attempts: " + attempts);
                break;
            } else {
                System.out.println("Enter a number.");
            }


        }   while (!correct) ;
        scanner.close();
    }
}