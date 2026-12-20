import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in) ; 
        int battery = sc.nextInt() ;
        int speed =0 ; 
        for(int i=1 ;i<=battery ; i++){
            if((battery)%i==0){
                speed=speed + i ;
                
            }
        }
        System.out.println(speed) ;
        sc.close() ;
    }
}
