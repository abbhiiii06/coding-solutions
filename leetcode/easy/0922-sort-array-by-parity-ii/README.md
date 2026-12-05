# Sort Array By Parity II

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers `nums`, half of the integers in `nums` are  **odd**, and the other half are  **even**.

Sort the array so that whenever `nums[i]` is odd, `i` is  **odd**, and whenever `nums[i]` is even, `i` is  **even**.

Return  *any answer array that satisfies this condition*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [4,2,5,7]
Output: [4,5,2,7]
Explanation: [4,7,2,5], [2,5,4,7], [2,7,4,5] would also have been accepted.

```

 **Example 2:** 

```
Input: nums = [2,3]
Output: [2,3]

```

 

 **Constraints:** 

- 2 <= nums.length <= 2 * 104
- nums.length is even.
- Half of the integers in nums are even.
- 0 <= nums[i] <= 1000

 

 **Follow Up:**  Could you solve it in-place?

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 75.53%)  
**Memory:** 48.1 MB (beats 56.12%)  
**Submitted:** 2026-12-05T12:45:03.242Z  

```java
class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int newarr[]=new int[nums.length];
        int i=0;
        int j=1;

        for(int z=0;z<nums.length;z++){
            if(nums[z]%2==0){
                newarr[i]=nums[z];
                i=i+2;
            }else{
                newarr[j]=nums[z];
                j=j+2;
            }
        }
        return newarr;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sort-array-by-parity-ii/)