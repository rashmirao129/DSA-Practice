
# Regular Expression Matching

**Platform:** LeetCode  
**Problem Number:** 10  
**Difficulty:** Hard  
**Language:** Java  
**Problem:** [Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/)

## Problem Overview

The objective is to determine whether an input string matches a given pattern completely.

The pattern supports two special characters:

- `.` matches any single character.
- `*` matches zero or more occurrences of the preceding element.

Partial matching is not sufficient. The entire input string must match the entire pattern.

## Solution Approach

Dynamic Programming with Memoization:

1. Use two indexes, `i` for the input string and `j` for the pattern.
2. Check whether the current characters match.
3. If the next pattern character is `*`, consider two possibilities:
   - Skip the preceding pattern character and `*`, representing zero occurrences.
   - If the current characters match, consume one input character while keeping the pattern index unchanged.
4. If there is no `*`, both current characters must match, and both indexes move forward.
5. Use a base case to check whether both strings have been completely processed.
6. Store calculated results in a two-dimensional memoization array to avoid repeated work.

## Java Solution

```java
class Solution {

    private Boolean[][] memo;

    private boolean match(String s, String p, int i, int j) {

        if (memo[i][j] != null) {
            return memo[i][j];
        }

        boolean ans;

        if (j == p.length()) {
            ans = (i == s.length());
        }

        else {

            boolean firstMatch = i < s.length() &&
                    (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');

            if (j + 1 < p.length() && p.charAt(j + 1) == '*') {

                ans = match(s, p, i, j + 2) ||
                      (firstMatch && match(s, p, i + 1, j));

            } else {

                ans = firstMatch && match(s, p, i + 1, j + 1);
            }
        }

        memo[i][j] = ans;

        return ans;
    }

    public boolean isMatch(String s, String p) {

        memo = new Boolean[s.length() + 1][p.length() + 1];

        return match(s, p, 0, 0);
    }
}
```

## Examples

| Input String | Pattern | Output |
|---|---|---|
| `"aa"` | `"a"` | `false` |
| `"aa"` | `"a*"` | `true` |
| `"ab"` | `".*"` | `true` |
| `"aab"` | `"c*a*b"` | `true` |
| `"mississippi"` | `"mis*is*p*."` | `false` |

## Complexity Analysis

- **Time Complexity:** O(n × m) - Each input and pattern index pair is calculated at most once.
- **Auxiliary Space:** O(n × m) - The memoization table stores the results of subproblems.

Here, n is the length of the input string and m is the length of the pattern.

## Concepts Learned

- String traversal
- Recursion
- Dynamic Programming
- Memoization
- Two-dimensional arrays
- Boolean wrapper class
- Pattern matching
- Character comparison
- `charAt()`
- Base cases
- Recursive branching
- Time and auxiliary space complexity
