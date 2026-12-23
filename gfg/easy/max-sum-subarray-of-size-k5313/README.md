# Max Sum Subarray of Size K

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers **arr[]** and a number **k**. Return the maximum sum of a subarray of size k.

 **Note:** A subarray is a contiguous part of any given array.

 **Examples:** 

```
Input: arr[] = [100, 200, 300, 400], k = 2
Output: 700
Explanation: arr2 + arr3 = 700, which is maximum.
``` ```
Input: arr[] = [1, 4, 2, 10, 23, 3, 1, 0, 20], k = 4
Output: 39
Explanation: arr1 + arr2 + arr3 + arr4 = 39, which is maximum.

``` ```
Input: arr[] = [100, 200, 300, 400], k = 1
Output: 400
Explanation: arr3 = 400, which is maximum.
```

## Solution

**Language:** Java  
**Runtime:** 0.37 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T02:42:46.177Z  

```java
class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int windowsum=0;
        for(int i=0;i<k;i++){
            windowsum+=arr[i];
        }
        int max=windowsum;
        for(int i=k;i<arr.length;i++){
            windowsum+=arr[i]-arr[i-k];
            max=Math.max(windowsum,max);
        }
        return max;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1)