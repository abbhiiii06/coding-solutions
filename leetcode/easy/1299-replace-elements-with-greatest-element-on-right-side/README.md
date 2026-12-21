# Replace Elements with Greatest Element on Right Side

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `arr`, replace every element in that array with the greatest element among the elements to its right, and replace the last element with `-1`.

After doing so, return the array.

 

Original
Java
 **Example 1:** 

```
Input: arr = [17,18,5,4,6,1]
Output: [18,6,6,6,1,-1]
Explanation: 
- index 0 --> the greatest element to the right of index 0 is index 1 (18).
- index 1 --> the greatest element to the right of index 1 is index 4 (6).
- index 2 --> the greatest element to the right of index 2 is index 4 (6).
- index 3 --> the greatest element to the right of index 3 is index 4 (6).
- index 4 --> the greatest element to the right of index 4 is index 5 (1).
- index 5 --> there are no elements to the right of index 5, so we put -1.

```

 **Example 2:** 

```
Input: arr = [400]
Output: [-1]
Explanation: There are no elements to the right of index 0.

```

 

 **Constraints:** 

- `1 <= arr.length <= 104`
- `1 <= arr[i] <= 105`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 99.83%)  
**Memory:** 49.2 MB (beats 5.98%)  
**Submitted:** 2026-12-21T01:49:00.863Z  

```java
class Solution {
    public int[] replaceElements(int[] arr) {
        int newarr[]=new int[arr.length];
        int max=-1;
        newarr[newarr.length-1]=max;
        int index=newarr.length-2;
        for(int i=arr.length-1;i>0;i--){
            if(arr[i]>max){
                max=arr[i];
                newarr[index]=max;
                index--;
            }else{
                newarr[index]=max;
                index--;
            }
        }
        return newarr;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/)