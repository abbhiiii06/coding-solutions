# Single Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a  **non-empty**  array of integers `nums`, every element appears  *twice*  except for one. Find that single one.

You must implement a solution with a linear runtime complexity and use only constant extra space.

 

Original
Java
 **Example 1:** 

 **Input:**  nums = [2,2,1]

 **Output:**  1

 **Example 2:** 

 **Input:**  nums = [4,1,2,1,2]

 **Output:**  4

 **Example 3:** 

 **Input:**  nums = [1]

 **Output:**  1

 

 **Constraints:** 

- 1 <= nums.length <= 3 * 104
- -3  *104 <= nums[i] <= 3*  104
- Each element in the array appears twice except for one element which appears only once.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.92%)  
**Memory:** 46.5 MB (beats 51.35%)  
**Submitted:** 2026-12-09T17:06:55.198Z  

```java
class Solution {
    public int singleNumber(int[] nums) {
      int singlnum=0;
      for(int i=0;i<nums.length;i++){
        singlnum^=nums[i];
      }
      return singlnum;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/single-number/)