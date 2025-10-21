import java.util.Random;
import java.util.Scanner;

public class DieRollar {
    private static int rollDie(Random rnd) {
        // rnd.nextInt(6) generates 0-5. Adding 1 shifts the range to 1-6.
        return rnd.nextInt(6) + 1;
    }

    public static void main(String[] args) {
        // Initialize objects for random number generation and user input
        Random rnd = new Random();
        Scanner scanner = new Scanner(System.in);
        String playAgain;

        System.out.println("Welcome to the Die Roller! We'll roll three dice until you hit a triple.");
        System.out.println("------------------------------------------------------------------------");

        // The outer do-while loop allows the user to play multiple rounds.
        do {
            int throwCount = 0;
            int die1, die2, die3, sum;
            boolean gotTriple = false;


            System.out.printf("\n%-6s | %-6s | %-6s | %-6s | %-4s\n",
                    "Roll", "Die 1", "Die 2", "Die 3", "Sum");
            System.out.println("-------+--------+--------+--------+------");

            // The inner while loop simulates the repeated rolls until the condition is met.
            while (!gotTriple) {
                throwCount++;

                // 1. Roll the three dice
                die1 = rollDie(rnd);
                die2 = rollDie(rnd);
                die3 = rollDie(rnd);
                sum = die1 + die2 + die3;


                System.out.printf("%-6d | %-6d | %-6d | %-6d | %-4d\n",
                        throwCount, die1, die2, die3, sum);

                // 3. Check for the termination condition: a triple
                if (die1 == die2 && die2 == die3) {
                    gotTriple = true;
                    System.out.println("\n🎉 TRIPLE ACHIEVED! (" + die1 + "s) after " + throwCount + " rolls. 🎉");
                }
            }

            // Prompt user for the next action to control the outer loop
            System.out.print("\nDo you want to play another round? (type 'yes' to continue, anything else to quit): ");
            playAgain = scanner.nextLine();

        } while (playAgain.equalsIgnoreCase("yes")); // Condition to continue looping

        System.out.println("\nThanks for playing! Goodbye.");
        scanner.close();
    }
}
