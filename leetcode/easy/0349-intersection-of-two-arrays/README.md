# Intersection of Two Arrays

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integer arrays `nums1` and `nums2`, return  *an array of their intersection*. Each element in the result must be  **unique**  and you may return the result in  **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2]

```

 **Example 2:** 

```
Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [9,4]
Explanation: [4,9] is also accepted.

```

 

 **Constraints:** 

- 1 <= nums1.length, nums2.length <= 1000
- 0 <= nums1[i], nums2[i] <= 1000

## Solution

**Language:** Java  
**Runtime:** 8 ms (beats 8.54%)  
**Memory:** 44.2 MB (beats 89.26%)  
**Submitted:** 2026-12-08T11:16:44.267Z  

```java
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer>se=new HashSet<>();
        int j=0;
        while(j<nums2.length){
            for(int i=0;i<nums1.length;i++){
                if(nums1[i]==nums2[j]){
                    se.add(nums2[j]);
                }
            }
            j++;
        }
        int k=0;
        int newarr[]=new int[se.size()];
        for(int n:se){
            newarr[k]=n;
            k++;
        }
        return newarr;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/intersection-of-two-arrays/)