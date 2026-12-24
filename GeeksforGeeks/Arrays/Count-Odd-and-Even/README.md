
# Count Odd and Even

**Platform:** GeeksforGeeks  
**Track:** Problem Solving  
**Category:** Arrays / Number Properties  
**Difficulty:** Basic  
**Language:** Java  
**Problem Link:** [Count Odd and Even](https://www.geeksforgeeks.org/problems/count-odd-even/1)

---

## Problem Overview

Given an array `arr[]` of positive integers, count the number of odd and even elements.

Return an integer array containing two elements:

- First element: Count of odd numbers.
- Second element: Count of even numbers.

## Examples

### Example 1

**Input:**

```text
arr = [1, 2, 3, 4, 5]
```

**Output:**

```text
[3, 2]
```

**Explanation:**

There are three odd elements (1, 3, 5) and two even elements (2, 4).

### Example 2

**Input:**

```text
arr = [1, 1]
```

**Output:**

```text
[2, 0]
```

**Explanation:**

Both elements are odd, and there are no even elements.

---

## Solution Approach

The problem is solved using array traversal and the modulo operator.

1. Initialize two counters, `odd` and `even`, to zero.
2. Traverse the array using an enhanced for loop.
3. Check whether each element is divisible by two using `% 2`.
4. If the remainder is zero, increment the even counter.
5. Otherwise, increment the odd counter.
6. Continue until every array element has been processed.
7. Return a new integer array containing the odd count followed by the even count.

---

## Java Solution

```java
class Solution {
    public int[] countOddEven(int[] arr) {

        int odd = 0;
        int even = 0;

        for (int num : arr) {

            if (num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        return new int[]{odd, even};
    }
}
```

---

## Code Explanation

### 1. Initialize the Counters

```java
int odd = 0;
int even = 0;
```

Creates separate counters for odd and even numbers.

### 2. Traverse the Array

```java
for (int num : arr)
```

Uses an enhanced for loop to visit every element in the array.

### 3. Check Whether the Number Is Even

```java
if (num % 2 == 0) {
    even++;
}
```

If the remainder after dividing by two is zero, the number is even. Increment the even counter.

### 4. Count Odd Numbers

```java
else {
    odd++;
}
```

If the number is not even, increment the odd counter.

### 5. Return Both Counts

```java
return new int[]{odd, even};
```

Returns an integer array containing the odd count first and the even count second.

---

## Dry Run

**Input:**

```text
arr = [1, 2, 3, 4, 5]
```

Initial values:

```text
odd = 0
even = 0
```

| Iteration | Element | Remainder (`num % 2`) | Type | Odd | Even |
|---|---:|---:|---|---:|---:|
| 1 | 1 | 1 | Odd | 1 | 0 |
| 2 | 2 | 0 | Even | 1 | 1 |
| 3 | 3 | 1 | Odd | 2 | 1 |
| 4 | 4 | 0 | Even | 2 | 2 |
| 5 | 5 | 1 | Odd | 3 | 2 |

**Final Output:**

```text
[3, 2]
```

---

## Complexity Analysis

Let `n` represent the number of elements in the array.

- **Time Complexity:** O(n), because every array element is visited exactly once.
- **Auxiliary Space:** O(1), because only two counter variables are maintained.

---

## Concepts Learned

- Java Arrays
- Array Traversal
- Enhanced For Loop
- Modulo Operator (`%`)
- Odd and Even Numbers
- Number Properties
- Conditional Statements
- Counter Variables
- Increment Operator (`++`)
- Returning Integer Arrays
- Time and Space Complexity

---

## Key Takeaways

- Use `% 2` to identify whether a number is odd or even.
- A remainder of zero indicates an even number.
- A nonzero remainder indicates an odd number for the positive inputs in this problem.
- Maintain separate counters for odd and even elements.
- Return the odd count first and the even count second.
- The solution requires only one array traversal.
- The overall time complexity is O(n), with O(1) auxiliary space.
