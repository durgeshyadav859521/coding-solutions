import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
      Scanner sc =new Scanner (System.in) ; 
      int dollar1 =sc.nextInt() ; 
      int cent1 = sc.nextInt() ;
      int dollar2=sc.nextInt() ; 
      int cent2 = sc.nextInt() ; 
      
      int total_cents= cent1+cent2 ;
      int dollar = total_cents/100 ;  
      int total_dollar= dollar1+dollar2+dollar  ;
      if (total_cents>=100){
        total_cents= total_cents%100 ;
        
      }
    System.out.println(total_dollar) ; 
    System.out.println(total_cents) ;
    }
}
