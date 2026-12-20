# Series - Oranges from the Growing Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

A teacher tells a story about an orange tree. The tree gives 6 oranges for the first time, 11 oranges the second time, and then the tree decides to give double the difference between the previous two quantities (6 and 11), in addition to 11 oranges, and so on.

Your task is to generate the first 'n' terms of the number of oranges the tree gives, based on the following pattern.

 **Input Format** 

An integer 'n' which denotes the number of terms to be printed in the series.

 **Constraints** 

NA

 **Output Format** 

Print the series, where each term is separated by a space.

 **Sample Input 0** 

```
6

```

 **Sample Output 0** 

```
6 11 21 36 56 81

```

 **Explanation 0** 

For example, if n = 6, the sequence is calculated as follows:

- 1st term: 6
- 2nd term: 6 + (5 × 1) = 11
- 3rd term: 11 + (5 × 2) = 21
- 4th term: 21 + (5 × 3) = 36
- 5th term: 36 + (5 × 4) = 56
- 6th term: 56 + (5 × 5) = 81

Thus, the final output for n = 6 is:

6,11,21,36,56,81.

 **Sample Input 1** 

```
3

```

 **Sample Output 1** 

```
6 11 21

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-20T13:15:29.112Z  

```java
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc =new Scanner (System.in)  ; 
       int n = sc.nextInt() ; 
       int sum= 6 ;
    
       for (int i = 0; i<n ; i++ ){
        sum =sum + (5*i) ; 
        System.out.print(sum+" ")  ;
       }
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/series-oranges-from-the-growing-tree/problem)