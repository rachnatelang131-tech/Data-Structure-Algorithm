import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        String B=sc.next();
        
        // 1. sum of A and B
        System.out.println(A.length()+ B.length());
        
        // 2.print "Yes" if A>B else "No"
        if(A.compareTo(B) > 0) {
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
        
        // 3. Capatalize first letter and print them on same line with a space
        String first = A.substring(0, 1).toUpperCase() + A.substring(1);
        String second = B.substring(0, 1).toUpperCase() + B.substring(1);

        System.out.println(first + " " + second);
        
        
    }
}



