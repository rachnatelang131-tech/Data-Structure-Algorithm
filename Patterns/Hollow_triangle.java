package Patterns;
public class Hollow_triangle {
    public static void main(String[] args) {

        int n = 5;

        for (int row = 1; row <= n; row++) {

            // For each row -> variable columns
            if (row == 1 || row == 2 || row == n) {

                for (int col = 1; col <= row; col++) {
                    System.out.print("* ");
                }
            }
            else {

                // Middle rows

                // 1 star
                System.out.print("* ");

                // (row - 2) spaces
                for (int col = 1; col <= (row - 2); col++) {
                    System.out.print("  ");
                }

                // 1 star
                System.out.print("* ");
            }

            // Move to next row
            System.out.println();
        }
    }
}