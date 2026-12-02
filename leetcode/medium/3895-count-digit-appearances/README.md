# Count Digit Appearances

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums` and an integer `digit`.

Return the total number of times `digit` appears in the decimal representation of all elements in `nums`.

 

Original
Java
 **Example 1:** 

 **Input:**  nums = [12,54,32,22], digit = 2

 **Output:**  4

 **Explanation:** 

The digit 2 appears once in 12 and 32, and twice in 22. Thus, the total number of times digit 2 appears is 4.

 **Example 2:** 

 **Input:**  nums = [1,34,7], digit = 9

 **Output:**  0

 **Explanation:** 

The digit 9 does not appear in the decimal representation of any element in `nums`, so the total number of times digit 9 appears is 0.

 

 **Constraints:** 

- 1 <= nums.length <= 1000
- 1 <= nums[i] <= 106​​​​​​​
- 0 <= digit <= 9

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 99.79%)  
**Memory:** 46.5 MB (beats 52.46%)  
**Submitted:** 2026-12-02T13:46:38.384Z  

```java
class Solution {
    public static int print(int n,int digit){
        int count=0;
        while(n>0){
            int let=n%10;
            if(let==digit){
                count++;
            }
            n=n/10;
        }
        return count;
    }
    public int countDigitOccurrences(int[] nums, int digit) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            sum+=print(n,digit);
        }
        return sum;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-digit-appearances/)