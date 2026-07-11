import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Random rand = new Random();
        int randomNum = rand.nextInt(100) + 1;

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Guess a number between 1 and 100:");

            // Check if the input is an integer
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter an integer only.");
                sc.next(); // Remove the invalid input
                continue;
            }

            int guess = sc.nextInt();

            System.out.println("Your guess is: " + guess);

            if (guess == randomNum) {
                System.out.println("🎉 Congratulations! You guessed the number.");
                break;
            } else if (guess < randomNum) {
                System.out.println("Your guess is too low. Try again.");
            } else {
                System.out.println("Your guess is too high. Try again.");
            }
        }

        sc.close();
    }
}