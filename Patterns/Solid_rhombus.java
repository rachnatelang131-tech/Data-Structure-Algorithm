package Patterns;

public class Solid_rhombus {
    public static void main(String[] args) {
        int n = 4;

        for(int row = 1; row <= n; row++) {
            // for each row -- spaces and columns
            for(int col = 1; col <= n-row; col++){
                System.out.print("  ");
            }
            // stars
            for(int col = 1; col <= n; col++){
                System.out.print("* ");
            }
            // move next line
            System.out.println();
        }
    }
}
