import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
   
   Scanner sc = new Scanner (System.in )  ; 
   if (sc.hasNext()) {
            char ch = sc.next().charAt(0);
            int asciiValue = ch;
            System.out.println(asciiValue);
        }
        sc.close();
   
    } 
}
