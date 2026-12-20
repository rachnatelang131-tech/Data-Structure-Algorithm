package Patterns;

public class Solid_rectangle {
    public static void main(String[] args) {

        int n = 3;
        // rows
        for(int row = 1; row <= n; row++){
            // for each row -> 5 columns
            for(int col = 1; col <= 5; col++){
                //to print star
                System.out.print("* ");
            }
            // move to next row
            System.out.println();
        }
    }
}
