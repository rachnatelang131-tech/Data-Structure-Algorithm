package Patterns;

public class Inverted_Right_Angled_Triangle {
    public static void main(String[] args) {

        int n = 5;

        for(int row = 1; row <= n; row++){
            // for each row => columns = n-row+1
            for(int col = 1; col <= n-row+1; col++){
                // to print stars
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
