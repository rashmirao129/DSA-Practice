
# Alternates in Array

**Platform:** GeeksforGeeks  
**Category:** Arrays  
**Difficulty:** Basic  
**Language:** Java  
**Problem:** [Alternates in an Array](https://www.geeksforgeeks.org/problems/print-alternate-elements-of-an-array/1)

## Problem Overview

The objective is to return the elements of an array in alternate order, starting from index 0.

The first element is selected, the second is skipped, and this process continues until the end of the array.

## Solution Approach

1. Create an empty `ArrayList<Integer>` to store the selected elements.
2. Start traversing the array from index 0.
3. Increment the index by 2 using `i += 2`.
4. Add each selected array element to the result ArrayList.
5. Return the resulting ArrayList.

## Java Solution

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> getAlternates(int arr[]) {

        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < arr.length; i += 2) {

            result.add(arr[i]);

        }

        return result;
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
[1, 3]
```

**Explanation:**

- Take index 0: 1
- Skip index 1: 2
- Take index 2: 3
- Skip index 3: 4

## Example 2

**Input:**

```text
arr[] = [1, 2, 3, 4, 5]
```

**Output:**

```text
[1, 3, 5]
```

**Explanation:**

- Take index 0: 1
- Skip index 1: 2
- Take index 2: 3
- Skip index 3: 4
- Take index 4: 5

## Complexity Analysis

- **Time Complexity:** O(n) - Approximately half of the array elements are visited.
- **Auxiliary Space:** O(n) - The returned ArrayList stores the selected elements. The additional working space is O(1).

## Concepts Learned

- Java methods
- Integer arrays
- Array indexing
- Array traversal
- `for` loops
- Increment by 2 (`i += 2`)
- ArrayList
- `add()`
- Returning an ArrayList
- Time and auxiliary space complexity
