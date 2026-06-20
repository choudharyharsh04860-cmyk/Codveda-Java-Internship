import java.util.Random;
import java.util.Scanner;

public class GuessMaster {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int secretNumber = random.nextInt(100) + 1;
        int attempts = 5;

        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have " + attempts + " attempts.");

        while(attempts > 0) {
            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();

            if(guess == secretNumber) {
                System.out.println("Congratulations! You guessed correctly.");
                break;
            } else if(guess > secretNumber) {
                System.out.println("Too High!");
            } else {
                System.out.println("Too Low!");
            }

            attempts--;
            System.out.println("Remaining Attempts: " + attempts);
        }

        if(attempts == 0) {
            System.out.println("Game Over! Number was: " + secretNumber);
        }

        sc.close();
    }
}