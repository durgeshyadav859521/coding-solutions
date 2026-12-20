import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
   Scanner sc = new Scanner (System.in) ; 
   int land= sc.nextInt() ; 
   int sum =4 ;
   System.out.print(sum) ; 
   for (int i=1 ;i<(land) ; i++ ){
    
     sum=sum + (i*i) ;
     System.out.print(" "+sum) ; 
   }
   sc.close()  ;
    }
}
