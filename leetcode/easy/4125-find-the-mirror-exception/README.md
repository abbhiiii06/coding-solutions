# Find the Mirror Exception

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums`.

An integer in `nums` is a  **Mirror Exception**  if reversing its digits (ignoring leading zeros) produces an integer that is not in `nums`.

Return the  **value**  of the Mirror Exception, or -1 if none exists.

It is guaranteed that  **at most**  one  **distinct**  value in `nums` is a Mirror Exception, even if it appears multiple times.

 

Original
Java
 **Example 1:** 

 **Input:**  nums = [19,18,18,18,91]

 **Output:**  18

 **Explanation:** 

- The distinct integers in nums are 18, 19, and 91.
- The reverse of 19 is 91, which is present in nums.
- The reverse of 91 is 19, which is present in nums.
- The reverse of 18 is 81, which is not present in nums.
- Therefore, 18 is the Mirror Exception.

 **Example 2:** 

 **Input:**  nums = [7]

 **Output:**  -1

 **Explanation:** 

- The reverse of 7 is 7 itself, which is present in nums.
- Therefore, no Mirror Exception exists, and we return -1.

 

 **Constraints:** 

- 1 <= nums.length <= 100
- 1 <= nums[i] <= 100
- It is guaranteed that at most one distinct value in nums is a Mirror Exception.

## Solution

**Language:** Java  
**Runtime:** 12 ms (beats 5.93%)  
**Memory:** 46.1 MB (beats 38.97%)  
**Submitted:** 2026-11-29T04:53:09.368Z  

```java
class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer>se=new HashSet();
        int a=-1;
        se.addAll(Arrays.stream(nums).boxed().toList());
        for(int i:se){
            int temp=i;
            int let=0,rev=0;
            while(temp>0){
                let=temp%10;
                rev=rev*10+let;
                temp=temp/10;
            }
            if(!se.contains(rev)){
                a=i;
                break;
            }
        }
        return a;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-the-mirror-exception/)