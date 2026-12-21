# Defanging an IP Address

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a valid (IPv4) IP `address`, return a defanged version of that IP address.

A *defanged IP address*  replaces every period `"."` with `"[.]"`.

 

Original
Java
 **Example 1:** 

```
Input: address = "1.1.1.1"
Output: "1[.]1[.]1[.]1"

```

 **Example 2:** 

```
Input: address = "255.100.50.0"
Output: "255[.]100[.]50[.]0"

```

 

 **Constraints:** 

- The given `address` is a valid IPv4 address.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.6 MB (beats 12.14%)  
**Submitted:** 2026-12-21T17:06:36.360Z  

```java
class Solution {
    public String defangIPaddr(String address) {

           return address.replace(".", "[.]");

        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/defanging-an-ip-address/)