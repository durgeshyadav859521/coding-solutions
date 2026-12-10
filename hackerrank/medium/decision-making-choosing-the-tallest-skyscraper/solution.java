import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int h1 = sc.nextInt();
    int h2 = sc.nextInt();
    int h3 = sc.nextInt();
    System.out.println(Math.max(h1, Math.max(h2, h3)));
   }
}
