# Sum of Square Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a non-negative integer `c`, decide whether there're two integers `a` and `b` such that `a2 + b2 = c`.

 

Original
Java
 **Example 1:** 

```
Input: c = 5
Output: true
Explanation: 1  *1 + 2*  2 = 5

```

 **Example 2:** 

```
Input: c = 3
Output: false

```

 

 **Constraints:** 

- 0 <= c <= 231 - 1

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 89.53%)  
**Memory:** 41.5 MB (beats 86.05%)  
**Submitted:** 2026-12-04T12:37:36.511Z  

```java
class Solution {
    public boolean judgeSquareSum(int c) {
        boolean a=false;
        long left=0;
        long right=(int)Math.sqrt(c);
        while(left<=right){
            long sum=(left*left)+(right*right);
            if(sum==c){
                a=true;
                break;
            }else if(sum<c){
                left++;
            }else{
                right--;
            }
        }
        return a;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sum-of-square-numbers/)