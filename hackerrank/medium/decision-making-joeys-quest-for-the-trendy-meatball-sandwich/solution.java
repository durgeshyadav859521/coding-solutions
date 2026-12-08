import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in) ; 
        int n = sc.nextInt() ; 
        int count =0 ; 
        if(100>=n || n>=1000){
            System.out.println("Invalid Number") ; 
        }
        else {
            int middle = (n / 10) % 10;
            if (middle % 3 == 0) {
                System.out.println("Trendy Number");
            } else {
                System.out.println("Not a Trendy Number");
            }
    }
}
}
