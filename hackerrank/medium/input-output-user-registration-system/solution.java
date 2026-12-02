import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int age = sc.nextInt();
            String name = sc.hasNext() ? sc.next() : "";
            System.out.println("User Details:") ;
            System.out.println("Name: "+ name) ;
            System.out.println("Age: " + age ) ;
        
        }
        
        sc.close();
    }
}
