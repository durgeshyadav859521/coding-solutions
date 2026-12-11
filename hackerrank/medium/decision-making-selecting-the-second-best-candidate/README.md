# Decision Making - Selecting the Second Best Candidate

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

A university is organizing an annual awards ceremony to honor the top students in a prestigious academic competition. After evaluating the scores of the top three finalists, the committee wants to determine the student who secured the second-highest score. Your task is to write a program that, given the scores of the three students, identifies the second-highest score to ensure fair recognition of the top achievers.

 **Input Format** 

Three integers, score1, score2, and score3, representing the scores of the three students

 **Constraints** 

NA

 **Output Format** 

Print the second-highest score as an integer.

 **Sample Input 0** 

```
85 92 78

```

 **Sample Output 0** 

```
85

```

 **Explanation 0** 

The scores are 85, 92, and 78. The second-highest score is 85.

 **Sample Input 1** 

```
67 67 89

```

 **Sample Output 1** 

```
67

```

 **Explanation 1** 

The scores are 67, 67, and 89. The second-highest score is 67.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T18:22:38.667Z  

```java
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a >= b && a >= c) {
            if(b >= c)
                System.out.println(b);
            else
                System.out.println(c);
        }
        else if(b >= a && b >= c) {
            if(a >= c)
                System.out.println(a);
            else
                System.out.println(c);
        }
        else {
            if(a >= b)
                System.out.println(a);
            else
                System.out.println(b);
        }
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/decision-making-selecting-the-second-best-candidate/problem)