# 18. 4Sum

**Platform:** LeetCode  
**Track:** Data Structures and Algorithms  
**Category:** Array, Two Pointers, Sorting  
**Difficulty:** Medium  
**Language:** Java  
**Problem:** [LeetCode 18 - 4Sum](https://leetcode.com/problems/4sum/)

---

## Problem Overview

Given an array of integers `nums` and an integer `target`, return all unique quadruplets:

`[nums[a], nums[b], nums[c], nums[d]]`

such that:

- `a`, `b`, `c`, and `d` are distinct indices.
- The sum of the four elements equals the target.
- The solution must not contain duplicate quadruplets.

The answer can be returned in any order.

## Examples

### Example 1

**Input:**
```text
nums = [1,0,-1,0,-2,2]
target = 0
```

**Output:**
```text
[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
```

### Example 2

**Input:**
```text
nums = [2,2,2,2,2]
target = 8
```

**Output:**
```text
[[2,2,2,2]]
```

## Explanation

The objective is to find four distinct elements whose sum equals the given target.

For example:

```text
nums = [1,0,-1,0,-2,2]
target = 0
```

After sorting:

```text
[-2,-1,0,0,1,2]
```

The valid quadruplets are:

```text
[-2,-1,1,2]
[-2,0,0,2]
[-1,0,0,1]
```

Each quadruplet contains four elements that add up to zero.

## Solution Approach

This solution uses sorting, nested loops, and the Two Pointers technique.

1. Sort the array to arrange elements in ascending order.
2. Use the first loop (`i`) to select the first element.
3. Use the second loop (`j`) to select the second element.
4. Initialize two pointers:
   - `left = j + 1`
   - `right = nums.length - 1`
5. Calculate the sum of the four selected elements.
6. If the sum equals the target, add the quadruplet to the result.
7. If the sum is smaller than the target, move `left` forward.
8. If the sum is greater than the target, move `right` backward.
9. Skip duplicate elements to avoid repeated quadruplets.
10. Return the result list.

## Java Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < n - 2; j++) {

                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                int left = j + 1;
                int right = n - 1;

                while (left < right) {

                    long sum = (long) nums[i] + nums[j]
                             + nums[left] + nums[right];

                    if (sum == target) {

                        result.add(Arrays.asList(
                            nums[i], nums[j], nums[left], nums[right]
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

                    } else if (sum < target) {

                        left++;

                    } else {

                        right--;
                    }
                }
            }
        }

        return result;
    }
}
```

## Code Explanation

| Code | Purpose |
|---|---|
| `Arrays.sort(nums)` | Sorts the array |
| `List<List<Integer>> result` | Stores unique quadruplets |
| `i` | Selects the first element |
| `j` | Selects the second element |
| `left` | Points to the third element |
| `right` | Points to the fourth element |
| `long sum` | Calculates the sum safely |
| `continue` | Skips duplicate elements |
| `result.add()` | Adds a valid quadruplet |
| `return result` | Returns all unique quadruplets |

## Dry Run

**Input:**

```text
nums = [1,0,-1,0,-2,2]
target = 0
```

**Step 1:** Sort the array.

```text
[-2,-1,0,0,1,2]
```

**Step 2:** Fix the first two elements and use two pointers to search for the remaining two.

**Step 3:** Compare the calculated sum with the target.

| Quadruplet | Sum | Result |
|---|---:|---|
| `[-2,-1,1,2]` | 0 | Valid |
| `[-2,0,0,2]` | 0 | Valid |
| `[-1,0,0,1]` | 0 | Valid |

**Final Output:**

```text
[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
```

## Complexity Analysis

**Time Complexity: O(n³)**

- Sorting takes O(n log n).
- Two nested loops take O(n²).
- The two-pointer traversal takes O(n) for each pair.
- Overall time complexity is O(n³).

**Space Complexity: O(log n)** auxiliary stack space for sorting, excluding the returned result.

## Concepts Learned

- Arrays
- Array Sorting
- Nested Loops
- Two Pointers Technique
- Java Collections
- ArrayList and List
- Duplicate Handling
- Integer Overflow
- Time and Space Complexity

## Key Takeaways

- Sorting helps simplify searching for valid combinations.
- Two pointers reduce the search time compared with using four nested loops.
- Duplicate handling ensures that each quadruplet appears only once.
- Using `long` prevents integer overflow when calculating the sum.
- The Two Pointers technique is useful for many array-based problems.
