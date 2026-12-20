import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int even = 2;
        int odd = 1;

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 1) {
                System.out.print(even + " ");
                even += 2;
            } else {
                System.out.print(odd + " ");
                odd += 2;
            }
        }

        sc.close();
    }
}
