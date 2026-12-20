package Patterns;

public class Right_angled_traingle {
    public static void main(String[] args) {

        int n = 5;

        for(int row = 1; row <= n; row++ ) {
            // for each row =  variable col
            // formula for col = col <= row i_e 1 <= row
            for(int col =1; col <= row; col++) {
                // print stars
                System.out.print("* ");
            }
            // move to next line
            System.out.println();
        }
    }
}
