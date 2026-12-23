
# Array with All Palindromes

**Platform:** GeeksforGeeks  
**Track:** Data Structures and Algorithms  
**Category:** Arrays  
**Difficulty:** Basic  
**Language:** Java  
**Problem:** [Array with All Palindromes](https://www.geeksforgeeks.org/problems/array-with-all-palindromes/1)

## Problem Overview

The objective is to check whether all elements in a given integer array are palindrome numbers.

A palindrome number reads the same forwards and backwards.

Return `true` if every element is a palindrome. Otherwise, return `false`.

## Example 1

**Input:**

```text
arr = [111, 222, 333, 444, 555]
```

**Output:**

```text
true
```

**Explanation:**

Every element reads the same forwards and backwards.

Therefore, all elements are palindromes.

## Example 2

**Input:**

```text
arr = [121, 131, 20]
```

**Output:**

```text
false
```

**Explanation:**

- 121 is a palindrome.
- 131 is a palindrome.
- 20 is not a palindrome because its reverse is 2.

Since one element is not a palindrome, the function returns `false`.

## Solution Approach

The problem can be solved using number reversal.

1. Traverse the array using an enhanced `for` loop.
2. For each number, store its original value.
3. Initialize a variable to store the reversed number.
4. Extract the last digit using the modulus operator (`% 10`).
5. Append the extracted digit to the reversed number.
6. Remove the last digit from the original number using integer division (`/ 10`).
7. Repeat until the number becomes zero.
8. Compare the original number with the reversed number.
9. If they are different, return `false` immediately.
10. If every number is a palindrome, return `true`.

## Java Solution

```java
class Solution {

    public static boolean isPalinArray(int[] arr) {

        for (int num : arr) {

            if (!isPalindrome(num)) {
                return false;
            }
        }

        return true;
    }

    private static boolean isPalindrome(int num) {

        int original = num;
        long reversed = 0;

        while (num > 0) {

            int digit = num % 10;

            reversed = reversed * 10 + digit;

            num = num / 10;
        }

        return original == reversed;
    }
}
```

## Code Explanation

**1. Define the Main Method**

```java
public static boolean isPalinArray(int[] arr)
```

Accepts an integer array and returns a boolean value indicating whether all elements are palindromes.

**2. Traverse the Array**

```java
for (int num : arr)
```

Uses an enhanced `for` loop to visit every element in the array.

**3. Check Each Number**

```java
if (!isPalindrome(num)) {
    return false;
}
```

Calls the helper method to check whether the current number is a palindrome.

The `!` operator reverses the boolean result.

If the number is not a palindrome, the function immediately returns `false`.

**4. Define the Helper Method**

```java
private static boolean isPalindrome(int num)
```

Creates a helper method that checks whether an individual number reads the same forwards and backwards.

**5. Store the Original Number**

```java
int original = num;
```

Stores the original value for comparison after reversing the number.

**6. Initialize the Reversed Number**

```java
long reversed = 0;
```

Initializes a variable to construct the reversed number.

The `long` data type provides additional range for the reversed value.

**7. Extract the Last Digit**

```java
int digit = num % 10;
```

Uses the modulus operator to extract the last digit.

**8. Build the Reversed Number**

```java
reversed = reversed * 10 + digit;
```

Shifts the current reversed number one decimal position and adds the extracted digit.

**9. Remove the Last Digit**

```java
num = num / 10;
```

Uses integer division to remove the last digit from the original number.

**10. Compare the Numbers**

```java
return original == reversed;
```

Returns `true` when the original number and reversed number are equal.

Otherwise, returns `false`.

**11. Return True When All Elements Pass**

```java
return true;
```

If the loop finishes without finding a non-palindrome, every element is a palindrome.

## Dry Run

Input:

```text
arr = [121, 131, 20]
```

| Number | Reversed Number | Palindrome? |
|---:|---:|---|
| 121 | 121 | Yes |
| 131 | 131 | Yes |
| 20 | 2 | No |

The function encounters a non-palindrome at `20` and returns `false`.

Final Output:

```text
false
```

## Complexity Analysis

- **Time Complexity:** O(n × d) — each of the `n` numbers may require examining its `d` digits.
- **Auxiliary Space:** O(1) — only a constant number of additional variables are used.

## Concepts Learned

- Arrays
- Enhanced `for` loops
- Helper methods
- Boolean return values
- Number reversal
- Modulus operator (`%`)
- Integer division (`/`)
- `while` loops
- `long` data type
- Comparison operators
- Early termination
- Time and space complexity

## Key Takeaways

- A palindrome reads the same forwards and backwards.
- The modulus operator extracts the last digit of a number.
- Integer division by 10 removes the last digit.
- Multiplying the reversed number by 10 makes room for the next digit.
- Helper methods make reusable logic easier to maintain.
- If one array element is not a palindrome, the function returns `false`.
- The solution uses O(1) auxiliary space.
