
# 17. Letter Combinations of a Phone Number

**Platform:** LeetCode  
**Track:** Problem Solving  
**Category:** Strings / Backtracking / Recursion  
**Difficulty:** Medium  
**Language:** Java  
**Problem Link:** [17. Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/)

---

## Problem Overview

Given a string containing digits from 2 to 9, return all possible letter combinations that the number could represent.

Each digit corresponds to a group of letters, similar to the keys on a traditional telephone keypad.

Digit 1 does not map to any letters.

The result can be returned in any order.

## Phone Number Mapping

| Digit | Letters |
|---|---|
| 2 | abc |
| 3 | def |
| 4 | ghi |
| 5 | jkl |
| 6 | mno |
| 7 | pqrs |
| 8 | tuv |
| 9 | wxyz |

## Examples

### Example 1

**Input:**

```text
digits = "23"
```

**Output:**

```text
["ad","ae","af","bd","be","bf","cd","ce","cf"]
```

**Explanation:**

Digit 2 represents `a`, `b`, and `c`.

Digit 3 represents `d`, `e`, and `f`.

Combining each letter from the first digit with each letter from the second digit gives nine unique combinations.

### Example 2

**Input:**

```text
digits = "2"
```

**Output:**

```text
["a","b","c"]
```

**Explanation:**

The digit 2 represents three letters, so the result contains three combinations.

---

## Solution Approach

The problem is solved using Backtracking and Recursion.

1. Create a mapping between digits and their corresponding letters.
2. Initialize an empty result list.
3. Start the backtracking process from index zero.
4. Retrieve the letters corresponding to the current digit.
5. Loop through each available letter.
6. Append the selected letter to the current combination.
7. Recursively process the next digit.
8. When all digits have been processed, add the completed combination to the result.
9. Remove the last selected letter to backtrack.
10. Continue until all possible combinations have been generated.

## Java Solution

```java
import java.util.*;

class Solution {

    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();

        if (digits == null || digits.isEmpty()) {
            return result;
        }

        String[] phone = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        backtrack(digits, 0, new StringBuilder(), result, phone);

        return result;
    }

    private void backtrack(
        String digits,
        int index,
        StringBuilder current,
        List<String> result,
        String[] phone
    ) {

        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        String letters = phone[digits.charAt(index) - '0'];

        for (int i = 0; i < letters.length(); i++) {

            current.append(letters.charAt(i));

            backtrack(digits, index + 1, current, result, phone);

            current.deleteCharAt(current.length() - 1);
        }
    }
}
```

---

## Code Explanation

### 1. Initialize the Result List

```java
List<String> result = new ArrayList<>();
```

Stores all the completed letter combinations.

### 2. Handle Empty Input

```java
if (digits == null || digits.isEmpty()) {
    return result;
}
```

Returns an empty list when no input digits are provided.

### 3. Create the Phone Mapping

```java
String[] phone = {
    "", "", "abc", "def", "ghi",
    "jkl", "mno", "pqrs", "tuv", "wxyz"
};
```

Maps each digit to its corresponding letters.

### 4. Start Backtracking

```java
backtrack(digits, 0, new StringBuilder(), result, phone);
```

Starts processing from the first digit with an empty combination.

### 5. Check the Base Condition

```java
if (index == digits.length()) {
    result.add(current.toString());
    return;
}
```

When all digits have been processed, the current combination is complete.

It is converted into a String and added to the result list.

### 6. Retrieve the Current Digit's Letters

```java
String letters = phone[digits.charAt(index) - '0'];
```

Retrieves the letters corresponding to the current digit.

### 7. Loop Through Available Letters

```java
for (int i = 0; i < letters.length(); i++)
```

Explores every available letter for the current digit.

### 8. Append a Letter

```java
current.append(letters.charAt(i));
```

Adds the selected character to the current combination.

### 9. Move to the Next Digit

```java
backtrack(digits, index + 1, current, result, phone);
```

Recursively processes the next digit.

### 10. Backtrack

```java
current.deleteCharAt(current.length() - 1);
```

Removes the previously selected character so that another letter can be explored.

### 11. Return the Result

```java
return result;
```

Returns all generated letter combinations.

---

## Dry Run

**Input:**

```text
digits = "23"
```

Phone mapping:

```text
2 = abc
3 = def
```

The algorithm first selects `a`.

It then combines `a` with all letters of digit 3:

```text
ad
ae
af
```

Next, it backtracks and selects `b`:

```text
bd
be
bf
```

Finally, it backtracks and selects `c`:

```text
cd
ce
cf
```

**Final Output:**

```text
["ad","ae","af","bd","be","bf","cd","ce","cf"]
```

A total of nine combinations are generated.

---

## Complexity Analysis

Let `n` represent the length of the input string.

- **Maximum number of combinations:** O(4ⁿ)
- **Time Complexity:** O(n × 4ⁿ), because each completed combination requires copying up to n characters.
- **Auxiliary Space:** O(n), for the recursion stack and current StringBuilder.
- **Output Space:** O(n × 4ⁿ), for storing all generated combinations.

The maximum number of combinations is 4ⁿ because digits 7 and 9 each map to four letters.

---

## Concepts Learned

- Java Strings
- Character Mapping
- Arrays
- ArrayList
- StringBuilder
- `charAt()`
- `append()`
- `deleteCharAt()`
- `toString()`
- Recursion
- Backtracking
- Base Conditions
- Recursive Calls
- Time and Space Complexity

---

## Key Takeaways

- Each phone digit maps to a group of letters.
- Backtracking explores all possible letter combinations.
- Recursion processes one digit at a time.
- StringBuilder helps construct combinations efficiently.
- The base condition identifies completed combinations.
- Backtracking removes the previously selected character before exploring another choice.
- The worst-case time complexity is O(n × 4ⁿ).
