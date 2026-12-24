
# 16. 3Sum Closest

**Platform:** LeetCode  
**Track:** Problem Solving  
**Category:** Arrays / Sorting / Two Pointers  
**Difficulty:** Medium  
**Language:** Java  
**Problem Link:** [16. 3Sum Closest](https://leetcode.com/problems/3sum-closest/)

---

## Problem Overview

Given an integer array `nums` and an integer `target`, find three integers at distinct indices such that their sum is closest to the target.

Return the sum of those three integers.

The problem guarantees that there is exactly one closest solution.

## Examples

### Example 1

**Input:**

```text
nums = [-1, 2, 1, -4]
target = 1
```

**Output:**

```text
2
```

**Explanation:**

The closest sum is:

`-1 + 2 + 1 = 2`

The difference between the sum and target is:

`|2 - 1| = 1`

### Example 2

**Input:**

```text
nums = [0, 0, 0]
target = 1
```

**Output:**

```text
0
```

**Explanation:**

The only possible triplet sums to zero, which is the closest sum to the target.

---

## Solution Approach

The problem is solved using Sorting and the Two Pointers technique.

1. Sort the input array in ascending order.
2. Initialize `closestSum` with the sum of the first three elements.
3. Iterate through the array and fix one number.
4. Initialize a left pointer immediately after the fixed number.
5. Initialize a right pointer at the last index.
6. Calculate the sum of the three selected numbers.
7. Compare the absolute difference between the current sum and the target with the difference for the current closest sum.
8. Update `closestSum` whenever a better sum is found.
9. If the sum equals the target, return immediately.
10. If the sum is smaller than the target, move the left pointer forward.
11. If the sum is greater than the target, move the right pointer backward.
12. Return the closest sum after checking the possible combinations.

---

## Java Solution

```java
import java.util.*;

class Solution {
    public int threeSumClosest(int[] nums, int target) {

        Arrays.sort(nums);

        int closestSum = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (Math.abs(sum - target) <
                    Math.abs(closestSum - target)) {
                    closestSum = sum;
                }

                if (sum == target) {
                    return sum;
                }

                else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return closestSum;
    }
}
```

---

## Code Explanation

### 1. Sort the Array

```java
Arrays.sort(nums);
```

Sorts the array in ascending order to enable the Two Pointers technique.

### 2. Initialize the Closest Sum

```java
int closestSum = nums[0] + nums[1] + nums[2];
```

Initializes the closest sum using the first three elements.

### 3. Fix the First Number

```java
for (int i = 0; i < nums.length - 2; i++)
```

Selects one number at a time as the first element of the triplet.

### 4. Initialize Two Pointers

```java
int left = i + 1;
int right = nums.length - 1;
```

Starts the left pointer immediately after the fixed number and the right pointer at the last index.

### 5. Calculate the Current Sum

```java
int sum = nums[i] + nums[left] + nums[right];
```

Calculates the sum of the three selected numbers.

### 6. Update the Closest Sum

```java
if (Math.abs(sum - target) <
    Math.abs(closestSum - target)) {
    closestSum = sum;
}
```

Uses `Math.abs()` to compare the difference between the current sum and target with the difference for the previous closest sum.

If the current sum is closer, update `closestSum`.

### 7. Check for an Exact Match

```java
if (sum == target) {
    return sum;
}
```

Returns immediately when the sum exactly equals the target.

### 8. Adjust the Pointers

If the sum is smaller than the target:

```java
left++;
```

Move the left pointer forward to increase the sum.

If the sum is greater than the target:

```java
right--;
```

Move the right pointer backward to decrease the sum.

### 9. Return the Closest Sum

```java
return closestSum;
```

Returns the closest sum found after searching the possible combinations.

---

## Dry Run

**Input:**

```text
nums = [-1, 2, 1, -4]
target = 1
```

After sorting:

```text
[-4, -1, 1, 2]
```

Initial closest sum:

```text
-4 + (-1) + 1 = -4
```

| Fixed | Left | Right | Sum | Difference | Closest Sum |
|---:|---:|---:|---:|---:|---:|
| -4 | -1 | 2 | -3 | 4 | -3 |
| -4 | 1 | 2 | -1 | 2 | -1 |
| -1 | 1 | 2 | 2 | 1 | 2 |

Final Output:

```text
2
```

The closest sum to the target `1` is `2`.

---

## Complexity Analysis

Let `n` represent the number of elements in the array.

- **Sorting:** O(n log n)
- **Outer loop:** O(n)
- **Two-pointer traversal:** O(n) for each fixed number
- **Overall Time Complexity:** O(n²)
- **Auxiliary Space:** O(log n) for the sorting stack, excluding the algorithm's constant extra variables.

---

## Concepts Learned

- Java Arrays
- `Arrays.sort()`
- Sorting Technique
- Two Pointers Technique
- `Math.abs()`
- Closest Sum Calculation
- Absolute Difference
- `for` Loops
- `while` Loops
- Conditional Statements
- Early Return
- Time and Space Complexity

---

## Key Takeaways

- Sorting makes the Two Pointers technique possible.
- Fix one number and search for the other two.
- Compare absolute differences to identify the closest sum.
- Update the closest sum whenever a better candidate is found.
- Move the left pointer when the sum is smaller than the target.
- Move the right pointer when the sum is greater than the target.
- Return immediately when an exact match is found.
- Duplicate-skipping logic is unnecessary because the output is a single integer.
- The solution achieves O(n²) time complexity.
