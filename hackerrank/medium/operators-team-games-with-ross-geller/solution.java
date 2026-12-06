import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner ( System.in) ; 
       int a = sc.nextInt() ; 
       int b = sc.nextInt() ; 
       int rem = a%b ; 
       int teamed=a/b ; 
       System.out.println("The number of friends in each team is "+ teamed + " and left out is " + rem ) ; 
    }
}
