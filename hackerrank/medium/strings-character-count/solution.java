import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in) ;
    String s= sc.next() ;
    int i = sc.nextInt() ; 
    char c= sc.next().charAt(0) ;
    int count =0 ;   
     for (int j=0 ; j<s.length() ; j++){
        
        if (s.charAt(j)== c){
            count ++  ; 
        }
     }
     System.out.println(count) ; 
    }
}
