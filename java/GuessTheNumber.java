import java.util.Scanner;

public class GuessTheNumber{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = 1 + (int) (100 * Math.random());
        int attempts = 10;
        boolean guessed = false;

        for (int i = 1; i <= attempts; i++) {
            System.out.printf("%nYou have %d attempts left.\nGuess the number: ", (attempts - i + 1));
            int guess = scanner.nextInt();

            if (guess == number) {
                System.out.println("Congratulations! You guessed the number!");
                guessed = true;
                break;
            } else if (guess < number) {
                System.out.println("The secret number is greater than this");
            } else {
                System.out.println("The secret number is smaller than this");
            }
        }

        if (!guessed) {
            System.out.println("\nGame over! The number was: " + number);
        }

        scanner.close();
    }
}
