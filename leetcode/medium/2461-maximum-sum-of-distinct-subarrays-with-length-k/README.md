# Maximum Sum of Distinct Subarrays With Length K

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums` and an integer `k`. Find the maximum subarray sum of all the subarrays of `nums` that meet the following conditions:

- The length of the subarray is `k`, and
- All the elements of the subarray are **distinct**.

Return *the maximum subarray sum of all the subarrays that meet the conditions**.* If no subarray meets the conditions, return `0`.

 *A **subarray** is a contiguous non-empty sequence of elements within an array.* 

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,5,4,2,9,9,9], k = 3
Output: 15
Explanation: The subarrays of nums with length 3 are:
- [1,5,4] which meets the requirements and has a sum of 10.
- [5,4,2] which meets the requirements and has a sum of 11.
- [4,2,9] which meets the requirements and has a sum of 15.
- [2,9,9] which does not meet the requirements because the element 9 is repeated.
- [9,9,9] which does not meet the requirements because the element 9 is repeated.
We return 15 because it is the maximum subarray sum of all the subarrays that meet the conditions

```

 **Example 2:** 

```
Input: nums = [4,4,4], k = 3
Output: 0
Explanation: The subarrays of nums with length 3 are:
- [4,4,4] which does not meet the requirements because the element 4 is repeated.
We return 0 because no subarrays meet the conditions.

```

 

 **Constraints:** 

- `1 <= k <= nums.length <= 105`
- `1 <= nums[i] <= 105`

## Solution

**Language:** Java  
**Runtime:** 64 ms (beats 8.51%)  
**Memory:** 92.1 MB (beats 94.18%)  
**Submitted:** 2026-12-30T02:42:02.519Z  

```java
class Solution {
    private long atMost(int[] nums,int k ){
        int left=0;
        long max=0;
        long sum=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int right=0;right<nums.length;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            sum+=nums[right];
            while(map.get(nums[right])>1 || right-left+1>k){
                map.put(nums[left],map.get(nums[left])-1);
                if(map.get(nums[left])==0){
                    map.remove(nums[left]);
                }
                sum-=nums[left];
                left++;
            }
            if(right-left+1==k) max=Math.max(max,sum);
        }
        return max;
    }
    public long maximumSubarraySum(int[] nums, int k) {
        return atMost(nums,k);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/)