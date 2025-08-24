import java.util.Random;
import java.util.Scanner;

public class Randomguess{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        
        boolean playAgain = true;
        int totalScore = 0;  // Track score across rounds
        
        System.out.println(" Welcome to the Number Guessing Game!");

        while (playAgain) {
            int target = rand.nextInt(100) + 1; // Random number 1–100
            int attempts = 0;
            int maxAttempts = 7;  // Limit number of tries per round
            boolean guessedCorrectly = false;

            System.out.println("\nI have chosen a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it!");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == target) {
                    System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
                    totalScore += (maxAttempts - attempts + 1); // More attempts left = higher score
                    guessedCorrectly = true;
                    break;
                } else if (guess < target) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println(" Out of attempts! The number was: " + target);
            }

            // Ask for another round
            System.out.print("\nDo you want to play another round? (yes/no): ");
            String response = sc.next().toLowerCase();
            playAgain = response.equals("yes");
        }

        // Final Score
        System.out.println("\n Game Over! Your final score is: " + totalScore);
        sc.close();
    }
}
