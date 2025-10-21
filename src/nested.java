public class nested
{
    public static void main(String[] args) {


        // Task 7: Nested Loop for 5x5 Square

        System.out.println("--- Task 7: 5x5 Square (5 rows, 5 stars per row) ---");

        // Outer loop controls the rows (i = 1 to 5)
        for (int i = 1; i <= 5; i++) {


            for (int j = 1; j <= 5; j++) {

                System.out.print("* ");
            }


            System.out.println();
        }

        System.out.println();
        // Task 6: Nested Loop for Inverted Triangle

        System.out.println("--- Task 6: Inverted Triangle (5 down to 1 stars) ---");


        for (int i = 5; i >= 1; i--) {



            for (int j = 1; j <= i; j++) {

                System.out.print("* ");
            }


            System.out.println();
        }

        System.out.println();
        System.out.println("--- Task 5: Growing Triangle (1 up to 5 stars) ---");

        // Outer loop controls the rows (i = 1 to 5)
        for (int i = 1; i <= 5; i++) {

            // Inner loop controls the columns/stars (j = 1 up to i)

            for (int j = 1; j <= i; j++) {

                System.out.print("* ");
            }

           System.out.println();
        }

        System.out.println();
    }
}
