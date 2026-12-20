# Looping - Coding Marathon

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

N number of people participated in a coding marathon where they were asked to solve some problems. Each problem carried 1 mark and at the end of the marathon, the total marks that each person achieved was calculated.

As an organizer, you have the list of the total marks that each person achieved. You have to calculate the sum of the marks of top K scorers from the list.

 **Input Format** 

- An integer N representing the number of participants.
- An integer K representing the number of top scorers to consider.
- A space-separated list of N integers representing the marks of each participant.

 **Constraints** 

NA

 **Output Format** 

A single integer representing the sum of the marks of the top K scorers.

 **Sample Input 0** 

```
4
2
4 1 2 5

```

 **Sample Output 0** 

```
9

```

 **Explanation 0** 

Top 2 scores are 5 and 4. Sum = 5+4 = 9.

 **Sample Input 1** 

```
4
3
4 3 6 1

```

 **Sample Output 1** 

```
13

```

 **Explanation 1** 

Top 3 scores are 6, 4 and 3. Sum = 6+4+3 = 13.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-20T11:48:37.646Z  

```java
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in) ;
        int n= sc.nextInt() ; 
        int k= sc.nextInt() ;   
        int[] marks = new int[n] ; 
        for (int i=0 ; i<n ; i++){
            marks[i] = sc.nextInt();
        }
         
        for (int i=0 ; i<n-1 ; i++){
            for (int j=0 ; j<n-i-1 ; j++){
                if (marks[j]<marks[j+1]){
                    int temp= marks[j] ; 
                    marks[j] =marks[j+1] ; 
                    marks[j+1] = temp ;
                }
            }
        }
        int sum=0 ; 
        for (int i=0 ; i<k ; i++){
            sum =sum+marks[i] ; 
        }
        System.out.println(sum ) ; 
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/looping-coding-marathon/problem)