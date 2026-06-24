import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * DecodeLabs Industrial Training Kit - Java Programming
 * Project 1: Number Guessing Game
 *
 * Goal:
 *   Generate a random number (1-100) and let the user guess it,
 *   giving "too high" / "too low" feedback until they get it right.
 *
 * Enhancements included:
 *   - Limited number of attempts (Attempt Limiter)
 *   - Score tracking across rounds
 *   - Multiple rounds via a do-while "Play Again?" loop
 *   - Defensive input validation (try-catch for InputMismatchException)
 */
public class DecodeLabs_Java_P1 {

    // Mission specs: range and attempt limit
    private static final int MIN_RANGE = 1;
    private static final int MAX_RANGE = 100;
    private static final int MAX_ATTEMPTS = 7; // ~log2(100) -> binary search efficiency

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int roundNumber = 1;
        boolean playAgain;

        System.out.println("==================================================");
        System.out.println(" Welcome to the DecodeLabs Number Guessing Game!");
        System.out.println(" Guess the number between " + MIN_RANGE + " and " + MAX_RANGE);
        System.out.println(" You have " + MAX_ATTEMPTS + " attempts per round.");
        System.out.println("==================================================");

        // Session Persistence: do-while loop for multiple rounds
        do {
            int roundScore = playRound(sc, random, roundNumber);
            totalScore += roundScore;

            System.out.println("\nRound " + roundNumber + " score: " + roundScore);
            System.out.println("Total score so far: " + totalScore);

            playAgain = askPlayAgain(sc);
            roundNumber++;

        } while (playAgain);

        System.out.println("\n==================================================");
        System.out.println(" Game Over! Final Score: " + totalScore);
        System.out.println(" Thanks for playing, Developer!");
        System.out.println("==================================================");

        sc.close();
    }

    /**
     * Plays a single round of the guessing game.
     * Returns the score earned this round (0 if not guessed within attempts).
     */
    private static int playRound(Scanner sc, Random random, int roundNumber) {
        // Stochastic Generation: random.nextInt(100) gives 0-99, so +1 shifts to 1-100
        int target = random.nextInt(MAX_RANGE) + MIN_RANGE;

        boolean win = false;
        int attemptsUsed = 0;

        System.out.println("\n--- Round " + roundNumber + " ---");

        // Logic Architecture: loop until win OR attempts run out
        while (!win && attemptsUsed < MAX_ATTEMPTS) {
            int remaining = MAX_ATTEMPTS - attemptsUsed;
            System.out.print("Enter your guess (" + remaining + " attempt(s) left): ");

            int guess;
            try {
                guess = sc.nextInt();
                sc.nextLine(); // Flush the buffer to avoid the "Scanner Trap"
            } catch (InputMismatchException e) {
                // Defensive Engineering: handle non-integer input without crashing
                System.out.println("Invalid input! Please enter a whole number.");
                sc.nextLine(); // clear the bad token from the buffer
                continue; // does not consume an attempt
            }

            attemptsUsed++;

            if (guess == target) {
                win = true;
                System.out.println("Correct! You guessed it in " + attemptsUsed + " attempt(s).");
            } else if (guess > target) {
                System.out.println("Too High!");
            } else {
                System.out.println("Too Low!");
            }
        }

        if (win) {
            // Score: more points for fewer attempts used
            int score = (MAX_ATTEMPTS - attemptsUsed + 1) * 10;
            return score;
        } else {
            System.out.println("Out of attempts! The number was: " + target);
            return 0;
        }
    }

    /**
     * Asks the user whether they want to play another round.
     * Validates the Y/N input defensively.
     */
    private static boolean askPlayAgain(Scanner sc) {
        while (true) {
            System.out.print("\nPlay Again? [Y/N]: ");
            String input = sc.nextLine().trim().toUpperCase();

            if (input.equals("Y")) {
                return true;
            } else if (input.equals("N")) {
                return false;
            } else {
                System.out.println("Please enter Y or N.");
            }
        }
    }
}