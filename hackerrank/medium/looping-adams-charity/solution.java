import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in)  ; 
        int first = sc.nextInt() ; 
        int sum= 0 ; 
        int i=1 ; 
        while (i<=first){
            sum = sum + (int) Math.pow(i, 2);
            i++ ; 
        }
        System.out.println(sum) ; 
        sc.close() ; 
    }
    
}
