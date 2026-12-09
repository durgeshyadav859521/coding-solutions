import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
                    int R1 = sc.nextInt();
                            int N = sc.nextInt();
                                    int R2 = sc.nextInt();
                                            int X = sc.nextInt();
                                            
                                                    float hours_min = (X + 59) / 60;
                                                    
                                                            if (hours_min <= N) {
                                                                        System.out.println((int) (hours_min * R1));
                                                                                } else {
                                                                                            int first_hours_cost = N * R1;
                                                                                                        float remaining_cost = (hours_min - N) * R2;
                                                                                                                    System.out.println((int) (remaining_cost + first_hours_cost));
                                                                                                                            }
                                                                                                                            
                                                                                                                                    sc.close();
                                                                                                                                        }
                                                                                                                                     }
