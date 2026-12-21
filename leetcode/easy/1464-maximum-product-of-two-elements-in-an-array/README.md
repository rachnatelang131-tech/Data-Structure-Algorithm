# Maximum Product of Two Elements in an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array of integers `nums`.

Choose two **different** indices `i` and `j` of that array.

Return the **maximum** value of `(nums[i] - 1) * (nums[j] - 1)`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,4,5,2]
Output: 12 
Explanation: If you choose the indices i=1 and j=2 (indexed from 0), you will get the maximum value, that is, (nums[1]-1) *(nums[2]-1) = (4-1)* (5-1) = 3*4 = 12. 

```

 **Example 2:** 

```
Input: nums = [1,5,4,5]
Output: 16
Explanation: Choosing the indices i=1 and j=3 (indexed from 0), you will get the maximum value of (5-1)*(5-1) = 16.

```

 **Example 3:** 

```
Input: nums = [3,7]
Output: 12

```

 

 **Constraints:** 

- `2 <= nums.length <= 500`
- `1 <= nums[i] <= 10^3`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.9 MB (beats 78.65%)  
**Submitted:** 2026-12-21T17:00:10.124Z  

```java
class Solution {
    public int maxProduct(int[] nums) {
        int smax = -1;
        int max = -1;

        for(int i = 0; i < nums.length; i++){
            if(max < nums[i]) {
                smax = max;
                max = nums[i];
            }
            else if(smax < nums[i]) {
                smax = nums[i];
            }
        }
        int ans = (max-1) * (smax-1);
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/)