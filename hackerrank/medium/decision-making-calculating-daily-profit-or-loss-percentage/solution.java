import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLong()) {
            return;
        }

        long investment = sc.nextLong();
        if (!sc.hasNextLong()) {
            return;
        }
        long earnings = sc.nextLong();

        if (investment < 0 || earnings < 0) {
            System.out.println("Invalid Input");
            return;
        }

        if (earnings > investment) {
            long profit = earnings - investment;
            double percentage = (profit * 100.0) / investment;
            System.out.printf("Profit - %.0f%%%n", percentage);
        } else if (earnings < investment) {
            long loss = investment - earnings;
            double percentage = (loss * 100.0) / investment;
            System.out.printf("Loss - %.0f%%%n", percentage);
        } else {
            System.out.println("No Profit, No Loss");
        }
    }
}
