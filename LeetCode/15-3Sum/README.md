
# 15. 3Sum

**Platform:** LeetCode  
**Track:** Problem Solving  
**Category:** Arrays / Sorting / Two Pointers  
**Difficulty:** Medium  
**Language:** Java  
**Problem Link:** [15. 3Sum](https://leetcode.com/problems/3sum/)

---

## Problem Overview

Given an integer array `nums`, find all unique triplets `[nums[i], nums[j], nums[k]]` such that:

`nums[i] + nums[j] + nums[k] == 0`

The conditions are:

- All three indices must be different.
- The sum of the three numbers must equal zero.
- Duplicate triplets must not appear in the result.

## Examples

### Example 1

**Input:**

```text
nums = [-1, 0, 1, 2, -1, -4]
```

**Output:**

```text
[[-1, -1, 2], [-1, 0, 1]]
```

**Explanation:**

The unique triplets are:

- `-1 + -1 + 2 = 0`
- `-1 + 0 + 1 = 0`

### Example 2

**Input:**

```text
nums = [0, 1, 1]
```

**Output:**

```text
[]
```

**Explanation:**

No three numbers can be selected whose sum equals zero.

### Example 3

**Input:**

```text
nums = [0, 0, 0]
```

**Output:**

```text
[[0, 0, 0]]
```

**Explanation:**

All three numbers sum to zero, producing one unique triplet.

---

## Solution Approach

The problem is solved using the Sorting and Two Pointers techniques.

1. Sort the input array in ascending order.
2. Iterate through the array and fix one number.
3. Skip duplicate fixed numbers.
4. Initialize a left pointer immediately after the fixed number.
5. Initialize a right pointer at the last index.
6. Calculate the sum of the three selected numbers.
7. If the sum is zero, add the triplet to the result.
8. Move both pointers inward and skip duplicate values.
9. If the sum is negative, move the left pointer forward.
10. If the sum is positive, move the right pointer backward.
11. Stop when the pointers meet.
12. Return all unique triplets.

An additional optimization is to stop the outer loop when the fixed number becomes positive, because the array is sorted.

---

## Java Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            if (nums[i] > 0) {
                break;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {

                    result.add(Arrays.asList(
                        nums[i],
                        nums[left],
                        nums[right]
                    ));

                    left++;
                    right--;

                    while (left < right &&
                           nums[left] == nums[left - 1]) {
                        left++;
                    }

                    while (left < right &&
                           nums[right] == nums[right + 1]) {
                        right--;
                    }

                } else if (sum < 0) {

                    left++;

                } else {

                    right--;
                }
            }
        }

        return result;
    }
}
```

---

## Code Explanation

### 1. Initialize the Result List

```java
List<List<Integer>> result = new ArrayList<>();
```

Stores all unique triplets.

### 2. Sort the Array

```java
Arrays.sort(nums);
```

Arranges the array in ascending order to enable the Two Pointers technique.

### 3. Fix the First Number

```java
for (int i = 0; i < nums.length - 2; i++)
```

Selects the first number of each potential triplet.

### 4. Skip Duplicate Fixed Numbers

```java
if (i > 0 && nums[i] == nums[i - 1]) {
    continue;
}
```

Prevents processing the same fixed number more than once.

### 5. Stop When the Fixed Number Is Positive

```java
if (nums[i] > 0) {
    break;
}
```

Since the array is sorted, the remaining numbers will also be positive. Therefore, no triplet can sum to zero.

### 6. Initialize Two Pointers

```java
int left = i + 1;
int right = nums.length - 1;
```

Starts the left pointer after the fixed number and the right pointer at the last index.

### 7. Calculate the Sum

```java
int sum = nums[i] + nums[left] + nums[right];
```

Calculates the sum of the three selected numbers.

### 8. Store a Valid Triplet

```java
if (sum == 0) {
    result.add(Arrays.asList(
        nums[i], nums[left], nums[right]
    ));
}
```

Adds the triplet when its sum equals zero.

### 9. Move Both Pointers

```java
left++;
right--;
```

Moves both pointers inward after finding a valid triplet.

### 10. Skip Duplicate Values

The left pointer skips repeated values:

```java
while (left < right &&
       nums[left] == nums[left - 1]) {
    left++;
}
```

The right pointer skips repeated values:

```java
while (left < right &&
       nums[right] == nums[right + 1]) {
    right--;
}
```

This prevents duplicate triplets.

### 11. Adjust Pointers Based on the Sum

- If the sum is negative, increment `left`.
- If the sum is positive, decrement `right`.

### 12. Return the Result

```java
return result;
```

Returns all unique triplets.

---

## Dry Run

**Input:**

```text
nums = [-1, 0, 1, 2, -1, -4]
```

After sorting:

```text
[-4, -1, -1, 0, 1, 2]
```

| Fixed | Left | Right | Sum | Action |
|---|---|---|---|---|
| -4 | -1 | 2 | -3 | Move left |
| -4 | -1 | 2 | -3 | Move left |
| -4 | 0 | 2 | -2 | Move left |
| -4 | 1 | 2 | -1 | Move left |
| -1 | -1 | 2 | 0 | Found triplet |
| -1 | 0 | 1 | 0 | Found triplet |

The duplicate fixed number `-1` is skipped in the next iteration.

**Final Output:**

```text
[[-1, -1, 2], [-1, 0, 1]]
```

---

## Complexity Analysis

Let `n` represent the number of elements in the array.

- **Sorting:** O(n log n)
- **Outer loop:** O(n)
- **Two-pointer traversal:** O(n) for each fixed number
- **Overall Time Complexity:** O(n²)
- **Auxiliary Space:** O(log n) for the sorting stack, excluding the output list.

The returned result list is not included in auxiliary space.

---

## Concepts Learned

- Java Arrays
- `Arrays.sort()`
- ArrayList
- Nested Lists
- Sorting Technique
- Two Pointers Technique
- Duplicate Handling
- `for` Loops
- `while` Loops
- Conditional Statements
- `continue` Statement
- `break` Statement
- `Arrays.asList()`
- Time and Space Complexity

---

## Key Takeaways

- Sorting makes the Two Pointers technique possible.
- Fix one number and search for the other two.
- Move the left pointer when the sum is too small.
- Move the right pointer when the sum is too large.
- Skip duplicate values to ensure unique triplets.
- Stop early when the fixed number becomes positive.
- The solution achieves O(n²) time complexity.
