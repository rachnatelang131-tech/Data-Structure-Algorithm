package Patterns;

public class Solid_Square {
    public static void main(String[] args) {

        int  n =4;

        for(int row = 1; row <= n; row++){
            // for each row -> n columns
            for(int col = 1; col <= n; col++){
                // print star
                System.out.print("* ");
            }
            // move to the next line or row
            System.out.println();
        }
    }

}
