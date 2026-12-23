
# Container With Most Water

**Platform:** LeetCode  
**Track:** Data Structures and Algorithms  
**Category:** Arrays / Two Pointers  
**Difficulty:** Medium  
**Language:** Java  
**Problem:** [Container With Most Water](https://leetcode.com/problems/container-with-most-water/)

## Problem Overview

The objective is to find two vertical lines in an integer array that can form a container capable of holding the maximum amount of water.

Each element in the array represents the height of a vertical line. The distance between two selected lines represents the width of the container.

The container's height is determined by the shorter of the two selected lines.

Return the maximum amount of water the container can store.

## Example 1

**Input:**

```text
height = [1,8,6,2,5,4,8,3,7]
```

**Output:**

```text
49
```

**Explanation:**

Selecting the lines at indices 1 and 8:

- Left height = 8
- Right height = 7
- Width = 8 - 1 = 7
- Minimum height = 7

Area = 7 × 7 = 49

Therefore, the maximum amount of water is 49.

## Example 2

**Input:**

```text
height = [1,1]
```

**Output:**

```text
1
```

**Explanation:**

- Width = 1 - 0 = 1
- Minimum height = 1

Area = 1 × 1 = 1

## Solution Approach

The problem can be solved efficiently using the Two Pointers technique.

1. Initialize a `left` pointer at the beginning of the array.
2. Initialize a `right` pointer at the end of the array.
3. Initialize `maxArea` to 0.
4. Continue while `left` is less than `right`.
5. Calculate the width using `right - left`.
6. Find the shorter height using `Math.min()`.
7. Calculate the current area by multiplying the width by the shorter height.
8. Update the maximum area using `Math.max()`.
9. Move the pointer that points to the shorter line inward.
10. Repeat until the pointers meet and return the maximum area.

Moving the shorter pointer is important because the shorter line limits the amount of water the container can hold.

Moving the taller pointer inward would reduce the width without providing a better limiting height.

## Java Solution

```java
class Solution {
    public int maxArea(int[] height) {

        int left = 0;
        int right = height.length - 1;

        int maxArea = 0;

        while (left < right) {

            int width = right - left;

            int minHeight = Math.min(height[left], height[right]);

            int area = width * minHeight;

            maxArea = Math.max(maxArea, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }
}
```

## Code Explanation

**1. Initialize Two Pointers**

```java
int left = 0;
int right = height.length - 1;
```

The left pointer starts at the first index, and the right pointer starts at the last index.

**2. Initialize Maximum Area**

```java
int maxArea = 0;
```

Stores the largest area found so far.

**3. Start the While Loop**

```java
while (left < right)
```

Continues processing while the two pointers have not met.

**4. Calculate Width**

```java
int width = right - left;
```

Calculates the distance between the selected lines.

**5. Find the Minimum Height**

```java
int minHeight = Math.min(height[left], height[right]);
```

Finds the shorter of the two selected lines because it determines the maximum water level.

**6. Calculate the Current Area**

```java
int area = width * minHeight;
```

Multiplies the width by the shorter height.

**7. Update the Maximum Area**

```java
maxArea = Math.max(maxArea, area);
```

Compares the current area with the maximum area found so far and keeps the larger value.

**8. Move the Shorter Pointer**

```java
if (height[left] < height[right]) {
    left++;
} else {
    right--;
}
```

Moves the pointer pointing to the shorter line inward.

When both heights are equal, the right pointer moves inward.

**9. Return the Result**

```java
return maxArea;
```

Returns the maximum amount of water the container can store.

## Dry Run

Input:

```text
height = [1,8,6,2,5,4,8,3,7]
```

Initial values:

- `left = 0`
- `right = 8`
- `maxArea = 0`

| Left | Right | Heights | Area | Maximum Area | Pointer Moved |
|---:|---:|---|---:|---:|---|
| 0 | 8 | 1, 7 | 8 | 8 | Left |
| 1 | 8 | 8, 7 | 49 | 49 | Right |
| 1 | 7 | 8, 3 | 18 | 49 | Right |
| 1 | 6 | 8, 8 | 40 | 49 | Right |
| 1 | 5 | 8, 4 | 16 | 49 | Right |
| 1 | 4 | 8, 5 | 15 | 49 | Right |
| 1 | 3 | 8, 2 | 4 | 49 | Right |
| 1 | 2 | 8, 6 | 6 | 49 | Right |

The loop stops when `left` is no longer less than `right`.

Final Output:

```text
49
```

## Complexity Analysis

- **Time Complexity:** O(n) — each pointer moves inward through the array at most once.
- **Auxiliary Space:** O(1) — only a constant number of variables are used.

## Concepts Learned

- Arrays
- Array indexing
- Two Pointers technique
- While loops
- `Math.min()`
- `Math.max()`
- Width and height calculations
- Area calculation
- Brute-force optimization
- Time and space complexity

## Key Takeaways

- The shorter of the two selected lines determines the container's height.
- The width is calculated using the difference between the two indices.
- The area is calculated by multiplying the width by the shorter height.
- Moving the shorter pointer helps search for a potentially larger container.
- The Two Pointers technique optimizes the brute-force O(n²) approach to O(n).
- The solution uses constant auxiliary space.
