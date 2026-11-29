
# 0004. Median of Two Sorted Arrays

**Platform:** LeetCode  
**Problem Link:** [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/)  
**Problem Number:** 4  
**Difficulty:** Hard  
**Topic:** Binary Search, Arrays  
**Language:** Java

---

## Problem Description

Given two sorted arrays `nums1` and `nums2` of sizes `m` and `n`, return the median of the two sorted arrays.

The overall time complexity must be:

`O(log(m + n))`

### What is a Median?

The median is the middle value of a sorted collection of numbers.

- If the total number of elements is odd, the median is the middle element.
- If the total number of elements is even, the median is the average of the two middle elements.

## Examples

### Example 1

**Input:**

```text
nums1 = [1, 3]
nums2 = [2]
```

**Combined sorted array:**

```text
[1, 2, 3]
```

**Output:**

```text
2.00000
```

**Explanation:**

There are three elements. The middle element is `2`.

### Example 2

**Input:**

```text
nums1 = [1, 2]
nums2 = [3, 4]
```

**Combined sorted array:**

```text
[1, 2, 3, 4]
```

**Output:**

```text
2.50000
```

**Explanation:**

There are four elements. The two middle elements are `2` and `3`.

Median = (2 + 3) / 2 = 2.5.

## Approach: Binary Search and Partitioning

The optimized approach uses binary search to find the correct partition between the two sorted arrays.

Instead of merging the arrays, we divide them into two halves:

- Left half
- Right half

The partition must satisfy two conditions:

1. The number of elements on the left side must be equal to the number on the right side, or one greater when the total is odd.
2. Every element on the left side must be less than or equal to every element on the right side.

### Step 1: Search the Smaller Array

If `nums1` is larger than `nums2`, swap the arrays.

This ensures that binary search is performed on the smaller array, reducing the search range.

### Step 2: Calculate the Left Partition Size

```java
int half = (m + n + 1) / 2;
```

The `+1` ensures that the left half contains one extra element when the total number of elements is odd.

### Step 3: Find the Partition Positions

```java
int i = low + (high - low) / 2;
int j = half - i;
```

- `i` represents the partition position in the first array.
- `j` represents the partition position in the second array.

The relationship is:

`i + j = half`

### Step 4: Identify the Boundary Elements

Four values are used to examine the partition:

- `maxLeft1`: Largest element on the left side of the first array.
- `minRight1`: Smallest element on the right side of the first array.
- `maxLeft2`: Largest element on the left side of the second array.
- `minRight2`: Smallest element on the right side of the second array.

`Integer.MIN_VALUE` and `Integer.MAX_VALUE` are used as boundary placeholders when a partition has no elements on one side.

### Step 5: Check the Partition

A valid partition must satisfy:

```java
maxLeft1 <= minRight2
```

and

```java
maxLeft2 <= minRight1
```

If both conditions are true, we have found the correct partition.

Otherwise, adjust the binary search range.

- If `maxLeft1 > minRight2`, move the first partition to the left.
- Otherwise, move it to the right.

### Step 6: Calculate the Median

For an odd number of elements:

```java
Math.max(maxLeft1, maxLeft2)
```

For an even number of elements:

```java
(Math.max(maxLeft1, maxLeft2)
 + Math.min(minRight1, minRight2)) / 2.0
```

## Java Solution

```java
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Always perform binary search on the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        // Number of elements required on the left side
        int half = (m + n + 1) / 2;

        while (low <= high) {

            // Partition positions
            int i = low + (high - low) / 2;
            int j = half - i;

            // Boundary values of both arrays
            int maxLeft1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int minRight1 = (i == m) ? Integer.MAX_VALUE : nums1[i];

            int maxLeft2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int minRight2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

            // Check whether the partition is valid
            if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {

                // Odd number of elements
                if ((m + n) % 2 == 1) {
                    return Math.max(maxLeft1, maxLeft2);
                }

                // Even number of elements
                return (Math.max(maxLeft1, maxLeft2)
                      + Math.min(minRight1, minRight2)) / 2.0;
            }

            // Move partition in the first array
            else if (maxLeft1 > minRight2) {
                high = i - 1;
            }

            else {
                low = i + 1;
            }
        }

        return 0.0;
    }
}
```

## Dry Run – Example 1

**Input:**

```text
nums1 = [1, 3]
nums2 = [2]
```

Since the first array is larger, we swap the arrays.

```text
nums1 = [2]
nums2 = [1, 3]

m = 1
n = 2
half = 2
```

**First iteration:**

```text
i = 0
j = 2
```

Partition:

```text
nums1: [ | 2]
nums2: [1, 3 | ]
```

The partition is invalid because `maxLeft2 = 3` is greater than `minRight1 = 2`.

Move the partition to the right.

**Second iteration:**

```text
i = 1
j = 1
```

Partition:

```text
nums1: [2 | ]
nums2: [1 | 3]
```

Boundary values:

```text
maxLeft1 = 2
minRight1 = +Infinity

maxLeft2 = 1
minRight2 = 3
```

Both partition conditions are satisfied.

The total number of elements is odd.

```text
Median = max(2, 1)
       = 2
```

**Output:**

```text
2.00000
```

## Dry Run – Example 2

**Input:**

```text
nums1 = [1, 2]
nums2 = [3, 4]
```

```text
m = 2
n = 2
half = 2
```

**First iteration:**

```text
i = 1
j = 1
```

Partition:

```text
nums1: [1 | 2]
nums2: [3 | 4]
```

The partition is invalid because `maxLeft2 = 3` is greater than `minRight1 = 2`.

Move the first partition to the right.

**Second iteration:**

```text
i = 2
j = 0
```

Partition:

```text
nums1: [1, 2 | ]
nums2: [ | 3, 4]
```

Both partition conditions are satisfied.

The total number of elements is even.

```text
Median = (2 + 3) / 2.0
       = 2.5
```

**Output:**

```text
2.50000
```

## Complexity Analysis

**Time Complexity: O(log(min(m, n)))**

Binary search is performed on the smaller array. This satisfies the required `O(log(m + n))` time complexity.

**Auxiliary Space Complexity: O(1)**

Only a fixed number of variables are used. No additional merged array or data structure is created.

## Edge Cases

- One input array is empty.
- Both arrays contain only one element.
- The arrays have different lengths.
- The combined number of elements is odd.
- The combined number of elements is even.
- Arrays contain negative numbers.
- Arrays contain duplicate values.

## Key Concepts Learned

- Median calculation
- Binary Search
- Sorted Arrays
- Partitioning
- Array indexing
- Boundary conditions
- `Integer.MIN_VALUE`
- `Integer.MAX_VALUE`
- Ternary operator (`? :`)
- `Math.max()`
- `Math.min()`
- Odd and even number checks
- Floating-point division

## Key Takeaway

The important idea behind this problem is to find the correct partition using binary search instead of merging the two arrays.

By checking only the boundary elements of both partitions, we can calculate the median efficiently.

This approach achieves logarithmic time complexity and constant auxiliary space.
