import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in); 
        String move= sc.next() ; 
        if(move.equals("rock")) {
            System.out.println("Paper") ; 
        
        }
        if(move.equals("paper")) {
            System.out.println("Scissors") ; 
        
        }
        if(move.equals("scissors")) {
            System.out.println("Rock") ; 
        
        }
    }
}
