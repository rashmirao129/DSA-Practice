import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        String B=sc.next();
        /* Enter your code here. Print output to STDOUT. */
        // 1. Sum of string lengths
        System.out.println(A.length() + B.length());

        // 2. Lexicographical comparison
        System.out.println(A.compareTo(B) > 0 ? "Yes" : "No");

        // 3. Capitalize the first letter of both strings
        String capitalizedA =
            A.substring(0, 1).toUpperCase() + A.substring(1);

        String capitalizedB =
            B.substring(0, 1).toUpperCase() + B.substring(1);

        System.out.println(capitalizedA + " " + capitalizedB);

        sc.close();
        
    }
}



