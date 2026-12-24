
# Count Smaller in Array

**Platform:** GeeksforGeeks  
**Track:** Problem Solving  
**Category:** Arrays / Array Traversal  
**Difficulty:** Basic  
**Language:** Java  
**Problem Link:** [Count Smaller in an Array - GeeksforGeeks Basic Arrays](https://www.geeksforgeeks.org/explore?category=Arrays&difficulty=Basic&page=1&sortBy=submissions)

---

## Problem Overview

Given an unsorted array `arr[]` and an integer `x`, count the number of elements that are less than or equal to `x`.

Return the total count.

Elements equal to `x` must also be included in the count.

## Examples

### Example 1

**Input:**

```text
x = 9
arr = [10, 1, 2, 8, 4, 5]
```

**Output:**

```text
5
```

**Explanation:**

The five qualifying elements are:

`1, 2, 8, 4, 5`

Each element is less than or equal to 9.

### Example 2

**Input:**

```text
x = 2
arr = [1, 2, 2, 5, 7, 2, 9]
```

**Output:**

```text
4
```

**Explanation:**

The four qualifying elements are:

`1, 2, 2, 2`

Elements equal to `x` are also counted.

---

## Solution Approach

The problem is solved using simple array traversal and conditional counting.

1. Initialize a counter variable to zero.
2. Traverse the entire array using an enhanced for loop.
3. Check whether the current element is less than or equal to `x`.
4. If the condition is true, increment the counter.
5. Continue until all elements have been checked.
6. Return the final count.

No sorting or additional data structures are required.

---

## Java Solution

```java
import java.util.*;

class Solution {
    public int countOfElements(int x, List<Integer> arr) {

        int count = 0;

        for (int num : arr) {

            if (num <= x) {
                count++;
            }
        }

        return count;
    }
}
```

---

## Code Explanation

### 1. Initialize the Counter

```java
int count = 0;
```

Stores the number of elements satisfying the given condition.

### 2. Traverse the Array

```java
for (int num : arr)
```

Uses an enhanced for loop to visit every element in the list.

### 3. Check the Condition

```java
if (num <= x)
```

Checks whether the current element is less than or equal to the given value `x`.

### 4. Increment the Counter

```java
count++;
```

Increments the counter whenever the condition is satisfied.

### 5. Return the Count

```java
return count;
```

Returns the total number of qualifying elements.

---

## Dry Run

**Input:**

```text
x = 9
arr = [10, 1, 2, 8, 4, 5]
```

Initial value:

```text
count = 0
```

| Iteration | Element | Condition | Count |
|---|---:|---|---:|
| 1 | 10 | 10 <= 9 → false | 0 |
| 2 | 1 | 1 <= 9 → true | 1 |
| 3 | 2 | 2 <= 9 → true | 2 |
| 4 | 8 | 8 <= 9 → true | 3 |
| 5 | 4 | 4 <= 9 → true | 4 |
| 6 | 5 | 5 <= 9 → true | 5 |

**Final Output:**

```text
5
```

---

## Complexity Analysis

Let `n` represent the number of elements in the array.

- **Time Complexity:** O(n), because every element is visited exactly once.
- **Auxiliary Space:** O(1), because only a fixed number of variables are used.

---

## Concepts Learned

- Java Collections
- List Interface
- ArrayList
- Array Traversal
- Enhanced For Loop
- Conditional Statements
- Comparison Operators
- Counter Variable
- Increment Operator
- Time and Space Complexity

---

## Key Takeaways

- Traverse the array and examine every element.
- Use the `<=` operator to include elements equal to `x`.
- Count duplicate values separately.
- No sorting or additional data structures are necessary.
- The solution achieves O(n) time complexity and O(1) auxiliary space.
