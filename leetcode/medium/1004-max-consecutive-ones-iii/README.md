# Max Consecutive Ones III

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary array `nums` and an integer `k`, return *the maximum number of consecutive* `1` *'s in the array if you can flip at most* `k` `0`'s.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
Output: 6
Explanation: [1,1,1,0,0,1,1,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
```

 **Example 2:** 

```
Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
Output: 10
Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `nums[i]` is either 0 or 1.
- `0 <= k <= nums.length`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 99.12%)  
**Memory:** 54.5 MB (beats 64.20%)  
**Submitted:** 2026-12-23T05:47:02.790Z  

```java
class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0,zero=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                zero++;
            }
            if(zero>k){
                if(nums[left]==0){
                    zero--;
                }
                left++;
            }
        }
        return nums.length-left;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones-iii/)