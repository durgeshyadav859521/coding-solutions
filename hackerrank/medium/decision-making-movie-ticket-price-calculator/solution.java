import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in) ; 
        int age = sc.nextInt() ; 
        double time = sc.nextDouble() ; 
        if (age<=13 || time==13.30){
            System.out.println("$2.00") ; 
        }
        else if(age>13){
            System.out.println("$5.00") ;
        }
        sc.close() ; 
    }
    
}
