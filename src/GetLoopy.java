public class GetLoopy
{
    public static void main(String[] args) {
        // Task 1: Count up by 1 from 0 to 30
        System.out.println("--- Task 1: Count 0 to 30 ---");

        // Loop starts at i=0, continues as long as i <= 30, and increments i by 1 (i++)
        for (int i = 0; i <= 30; i++) {
            // Use print and a space/tab to display the numbers on one line
            System.out.print(i + "\t");
        }

        // Print a newline at the end to separate the output from any following text
        System.out.println();
        System.out.println("--- Task 2: Count 30 to 0 ---");

        // Loop starts at 30, continues while i >= 0, decrements by 1
        for (int i = 30; i >= 0; i--) {

            System.out.print(i + "\t");
        }

        // Print a newline at the end
        System.out.println();
        System.out.println();

        // ===================================
        // Task 3: Count up by 3 from 0 to 18
        // ===================================
        System.out.println("--- Task 3: Count Up by 3 (0 to 18) ---");

        // Loop starts at 0, continues while i <= 18, increments by 3 (i += 3)
        for (int i = 0; i <= 18; i += 3) {

            System.out.print(i + "\t");
        }

        // Print a newline at the end
        System.out.println();
        // Print a newline for visual separation
        System.out.println();

        // ===================================
        // Task 4: Count down by 2 from 10 to 0
        // ===================================
        System.out.println("--- Task 4: Count Down by 2 (10 to 0) ---");

        // Loop starts at 10, continues while i >= 0, decrements by 2 (i -= 2)
        for (int i = 10; i >= 0; i -= 2) {

            System.out.print(i + "\t");
        }

    }
}

