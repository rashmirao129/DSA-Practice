
# Sum of Array

**Platform:** GeeksforGeeks  
**Category:** Arrays  
**Difficulty:** Basic  
**Language:** Java  
**Problem:** [Sum of Array](https://www.geeksforgeeks.org/problems/sum-all-array-elements/1)

## Problem Overview

The objective is to calculate and return the sum of all elements in a given integer array.

## Solution Approach

1. Initialize a variable `sum` to 0.
2. Traverse the array using a `for` loop.
3. Access each element using its index.
4. Add the current element to `sum`.
5. After processing all elements, return the final sum.

## Java Solution

```java
class Solution {
    public int arraySum(int arr[]) {

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        return sum;
    }
}
```

## Example 1

**Input:**

```text
arr[] = [1, 2, 3, 4]
```

**Output:**

```text
10
```

**Explanation:**

1 + 2 + 3 + 4 = 10.

## Example 2

**Input:**

```text
arr[] = [1, 3, 3]
```

**Output:**

```text
7
```

**Explanation:**

1 + 3 + 3 = 7.

## Complexity Analysis

- **Time Complexity:** O(n) - Each array element is visited exactly once.
- **Auxiliary Space:** O(1) - Only a fixed number of additional variables are used.

## Concepts Learned

- Java methods
- Integer arrays
- Array traversal
- `arr.length`
- `for` loops
- Accumulator variables
- Increment operator
- Returning values
- Time and auxiliary space complexity
