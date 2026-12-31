# Contains Duplicate II

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums` and an integer `k`, return `true` *if there are two **distinct indices*** `i` *and* `j` *in the array such that* `nums[i] == nums[j]` *and* `abs(i - j) <= k`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3,1], k = 3
Output: true

```

 **Example 2:** 

```
Input: nums = [1,0,1,1], k = 1
Output: true

```

 **Example 3:** 

```
Input: nums = [1,2,3,1,2,3], k = 2
Output: false

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-109 <= nums[i] <= 109`
- `0 <= k <= 105`

## Solution

**Language:** Java  
**Runtime:** 32 ms (beats 50.31%)  
**Memory:** 128.9 MB (beats 5.22%)  
**Submitted:** 2026-12-31T02:52:44.176Z  

```java
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
       boolean a=false;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int right=0;right<nums.length;right++){
            if(map.containsKey(nums[right])){
                int ab=map.get(nums[right]);
                if(right-ab<=k){
                    a=true;
                    break;
                }
            }
            map.put(nums[right],right);
        }

       return a;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/contains-duplicate-ii/)