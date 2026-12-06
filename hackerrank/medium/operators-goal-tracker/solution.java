import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in) ; 
        int a = sc.nextInt() ; 
        int b =sc.nextInt() ; 
        int c = sc.nextInt() ; 
        int d = a-b ; 
        int rem = d/c ; 
        if (d==0){
            rem =0 ;
        }
        else {
            rem = (int) Math.round((double) d / c);
        }
        System.out.println(rem) ;
     }
}
