import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double amount = sc.nextDouble();
        double rate = sc.nextDouble();
        double time = sc.nextDouble();

        double interest = (amount * rate * time) / 100.0;
        double total_amount = amount + interest;
        double discount = 0.02 * interest;
        double final_settlement = total_amount - discount;

        System.out.printf(
            "Interest: %.2f%nTotal Amount: %.2f%nDiscount: %.2f%nFinal Settlement Amount: %.2f%n",
            interest, total_amount, discount, final_settlement
        );      
        
    }      

}
