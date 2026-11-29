
# 0005. Longest Palindromic Substring

**Platform:** LeetCode  
**Problem Link:** [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/)  
**Problem Number:** 5  
**Difficulty:** Medium  
**Topic:** Strings, Two Pointers, Expand Around Center  
**Language:** Java

---

## Problem Description

Given a string `s`, return the longest palindromic substring in `s`.

A palindrome is a sequence of characters that reads the same forward and backward.

A substring is a continuous sequence of characters within a string.

The goal is to find the longest continuous substring that is also a palindrome.

## Examples

### Example 1

**Input:**

```text
s = "babad"
```

**Output:**

```text
"bab"
```

**Explanation:**

"bab" is the longest palindromic substring.

"aba" is also a valid answer.

### Example 2

**Input:**

```text
s = "cbbd"
```

**Output:**

```text
"bb"
```

**Explanation:**

"bb" is the longest palindromic substring.

## Approach: Expand Around Center

The optimized approach used in this solution is called Expand Around Center.

Every palindrome has a center, and there are two possible types:

### 1. Odd-Length Palindrome

An odd-length palindrome has one character at its center.

Example:

```text
b a b
  ^
```

The center is the character `a`.

We expand outward and compare the characters on both sides.

### 2. Even-Length Palindrome

An even-length palindrome has its center between two characters.

Example:

```text
c b b d
  ^ ^
```

The two adjacent `b` characters form the center.

We expand outward and compare the characters on both sides.

The algorithm checks both types of centers to find the longest palindrome.

## Algorithm

1. Initialize `start` and `end` to store the boundaries of the longest palindrome.
2. Iterate through every character in the input string.
3. Consider each character as the center of an odd-length palindrome.
4. Consider the gap between adjacent characters as the center of an even-length palindrome.
5. Expand outward while the characters on both sides match.
6. Calculate the lengths of both palindromes.
7. Update the starting and ending indices whenever a longer palindrome is found.
8. Return the longest palindromic substring.

## Java Solution

```java
class Solution {
    public String longestPalindrome(String s) {

        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {

            // Check odd-length palindromes
            int oddLength = expandAroundCenter(s, i, i);

            // Check even-length palindromes
            int evenLength = expandAroundCenter(s, i, i + 1);

            int maxLength = Math.max(oddLength, evenLength);

            // Update the longest palindrome boundaries
            if (maxLength > end - start + 1) {
                start = i - (maxLength - 1) / 2;
                end = i + maxLength / 2;
            }
        }

        return s.substring(start, end + 1);
    }

    private int expandAroundCenter(String s, int left, int right) {

        while (left >= 0 &&
               right < s.length() &&
               s.charAt(left) == s.charAt(right)) {

            left--;
            right++;
        }

        return right - left - 1;
    }
}
```

## Code Explanation

### 1. Initialize the Boundaries

```java
int start = 0;
int end = 0;
```

These variables store the starting and ending indices of the longest palindrome found so far.

### 2. Iterate Through the String

```java
for (int i = 0; i < s.length(); i++)
```

The loop visits every character in the input string.

Each position is considered as a possible palindrome center.

### 3. Check Odd-Length Palindromes

```java
int oddLength = expandAroundCenter(s, i, i);
```

Both pointers start at the same index because an odd-length palindrome has one central character.

### 4. Check Even-Length Palindromes

```java
int evenLength = expandAroundCenter(s, i, i + 1);
```

The two pointers start at adjacent indices because an even-length palindrome has its center between two characters.

### 5. Find the Maximum Length

```java
int maxLength = Math.max(oddLength, evenLength);
```

`Math.max()` returns the larger length between the odd-length and even-length palindromes.

### 6. Update the Longest Palindrome

```java
if (maxLength > end - start + 1) {
    start = i - (maxLength - 1) / 2;
    end = i + maxLength / 2;
}
```

- `end - start + 1` calculates the current palindrome length.
- `start` stores the new starting index.
- `end` stores the new ending index.

The boundaries are updated only when a longer palindrome is found.

### 7. Return the Result

```java
return s.substring(start, end + 1);
```

`substring()` extracts the required characters.

The ending index is exclusive, so we use `end + 1` to include the final character.

### 8. Expand Around Center Helper Method

```java
private int expandAroundCenter(String s, int left, int right)
```

This helper method expands from a given center and returns the palindrome length.

The parameters are:

- `s`: Input string.
- `left`: Left pointer.
- `right`: Right pointer.

The expansion continues while:

```java
left >= 0 &&
right < s.length() &&
s.charAt(left) == s.charAt(right)
```

These conditions ensure that:

- The left pointer stays within the string.
- The right pointer stays within the string.
- Both characters are equal.

After each successful comparison:

```java
left--;
right++;
```

The pointers move outward.

Finally:

```java
return right - left - 1;
```

Returns the length of the palindrome.

The subtraction by one accounts for the final pointer movement beyond the matching palindrome.

## Dry Run – Example 1

**Input:**

```text
s = "babad"
```

Index positions:

```text
Index:  0  1  2  3  4
String: b  a  b  a  d
```

Initially:

```java
start = 0;
end = 0;
```

### Iteration 1: i = 0

Odd-length palindrome:

```text
b a b a d
^
```

Palindrome = `"b"`

Length = 1.

Even-length palindrome:

The characters at indices 0 and 1 do not match.

Length = 0.

Maximum length = 1.

No update is required.

### Iteration 2: i = 1

Odd-length palindrome:

```text
b a b
^   ^
```

Both characters match.

Palindrome = `"bab"`

Length = 3.

Even-length palindrome:

The characters at indices 1 and 2 do not match.

Length = 0.

Maximum length = 3.

Update:

```java
start = 0;
end = 2;
```

### Iteration 3: i = 2

Odd-length palindrome:

```text
a b a
^   ^
```

Both characters match.

Palindrome = `"aba"`

Length = 3.

It is also a valid longest palindrome, but the current palindrome has the same length.

Since the condition uses `>`, the existing answer remains `"bab"`.

### Final Result

```java
return s.substring(0, 3);
```

**Output:**

```text
"bab"
```

## Dry Run – Example 2

**Input:**

```text
s = "cbbd"
```

Index positions:

```text
Index:  0  1  2  3
String: c  b  b  d
```

Initially:

```java
start = 0;
end = 0;
```

When `i = 1`:

Odd-length palindrome:

```text
c b b d
  ^
```

Palindrome = `"b"`

Length = 1.

Even-length palindrome:

```text
c b b d
  ^ ^
```

The two `b` characters match.

Expanding further, the next characters `c` and `d` do not match.

Palindrome = `"bb"`

Length = 2.

Maximum length = 2.

Update:

```java
start = 1;
end = 2;
```

### Final Result

```java
return s.substring(1, 3);
```

**Output:**

```text
"bb"
```

## Complexity Analysis

**Time Complexity: O(n²)**

There are `2n - 1` possible palindrome centers.

Each center can expand up to O(n) characters in the worst case.

Therefore, the overall time complexity is O(n²).

**Auxiliary Space Complexity: O(1)**

Only a fixed number of variables and pointers are used.

No additional arrays or data structures are created.

## Edge Cases

- A string containing only one character.
- A string containing all identical characters.
- A string with no palindrome longer than one character.
- An odd-length palindrome.
- An even-length palindrome.
- Multiple palindromic substrings having the same maximum length.

## Key Concepts Learned

- String manipulation
- Palindrome
- Substring
- Odd-length and even-length palindromes
- Expand Around Center technique
- Two pointers
- `String.length()`
- `String.charAt()`
- `String.substring()`
- `Math.max()`
- `while` loop
- Helper methods
- Boundary conditions

## Key Takeaway

A palindrome is symmetric around its center.

Instead of generating every possible substring and checking whether it is a palindrome, we expand outward from every possible center.

By considering both odd-length and even-length centers, we can identify the longest palindromic substring efficiently.

This approach achieves O(n²) time complexity and O(1) auxiliary space.
