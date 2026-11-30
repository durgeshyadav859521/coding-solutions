# Add Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two non-negative integers, `num1` and `num2` represented as string, return  *the sum of*  `num1`  *and*  `num2`  *as a string*.

You must solve the problem without using any built-in library for handling large integers (such as `BigInteger`). You must also not convert the inputs to integers directly.

 

Original
C++
 **Example 1:** 

```
Input: num1 = "11", num2 = "123"
Output: "134"

```

 **Example 2:** 

```
Input: num1 = "456", num2 = "77"
Output: "533"

```

 **Example 3:** 

```
Input: num1 = "0", num2 = "0"
Output: "0"

```

 

 **Constraints:** 

- 1 <= num1.length, num2.length <= 104
- num1 and num2 consist of only digits.
- num1 and num2 don't have any leading zeros except for the zero itself.

## Solution

**Language:** C++  
**Runtime:** 1 ms (beats 49.34%)  
**Memory:** 8.9 MB (beats 89.77%)  
**Submitted:** 2026-11-30T20:10:21.641Z  

```cpp
class Solution {
public:
    string addStrings(string num1, string num2) {
        int index1=num1.size()-1 ; 
        int index2=num2.size()-1  ; 
        string ans ; 
        int carry =0 ; int  sum; 
        while (index1>=0&& index2>=0){
            sum=(num1[index1]-'0') +(num2[index2]-'0' +carry) ; 
            carry=sum/10 ; 
            char c='0'+(sum%10) ;
            ans+=c ; 
            index2-- ; 
            index1-- ; //Addition done from previous 
         }
        // To add the remaining 
        while (index1>=0){
            sum = (num1[index1]-'0') +carry ; 
            carry =sum/10 ; 
            char c ='0'+(sum%10) ;
            ans+=c ;
            index1-- ; 



        }
        while(index2>=0){
            sum = (num2[index2]-'0') +carry ; 
            carry =sum/10 ; 
            char c ='0'+(sum%10) ;
            ans+=c ;
            index2-- ; 
        }
        if (carry){
            ans+='1' ; 
           
        }
         reverse(ans.begin(), ans.end()) ;
        return ans  ; 


        
    }
};
```

---

[View on LeetCode](https://leetcode.com/problems/add-strings/)