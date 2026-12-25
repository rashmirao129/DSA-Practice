
# Java Substring

**Platform:** HackerRank  
**Track:** Java  
**Category:** Strings  
**Difficulty:** Easy  
**Language:** Java  
**Problem Link:** [Java Substring](https://www.hackerrank.com/challenges/java-substring/problem)

---

## Problem Overview

Given a string `S` and two indices, `start` and `end`, print the substring beginning at the starting index and ending immediately before the ending index.

The challenge uses Java's `String.substring()` method.

Important: The starting index is inclusive, while the ending index is exclusive.

## Example

**Input:**

```text
Helloworld
3 7
```

**Output:**

```text
lowo
```

**Explanation:**

The substring begins at index 3 and ends immediately before index 7.

The selected characters are:

- Index 3: l
- Index 4: o
- Index 5: w
- Index 6: o

Therefore, the output is `lowo`.

---

## Solution Approach

The problem is solved using Java's built-in `substring()` method.

1. Read the input string.
2. Read the starting index.
3. Read the ending index.
4. Call `substring(start, end)` on the input string.
5. Print the extracted substring.

Java automatically handles the character extraction, so no loop is required.

---

## Java Solution

```java
import java.util.*;

public class Solution {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        String S = in.next();

        int start = in.nextInt();

        int end = in.nextInt();

        System.out.println(S.substring(start, end));

        in.close();
    }
}
```

---

## Code Explanation

### 1. Import Java Utilities

```java
import java.util.*;
```

Allows us to use the Scanner class.

### 2. Create a Scanner

```java
Scanner in = new Scanner(System.in);
```

Creates a Scanner object to read input.

### 3. Read the Input String

```java
String S = in.next();
```

Reads the given string.

### 4. Read the Starting Index

```java
int start = in.nextInt();
```

Reads the starting position of the substring.

### 5. Read the Ending Index

```java
int end = in.nextInt();
```

Reads the ending position of the substring.

### 6. Extract and Print the Substring

```java
System.out.println(S.substring(start, end));
```

Extracts the characters starting at `start` and ending before `end`.

### 7. Close the Scanner

```java
in.close();
```

Closes the input Scanner.

---

## Dry Run

**Input:**

```text
Helloworld
3 7
```

String indexes:

| Index | Character | Selected |
|---|---|---|
| 0 | H | No |
| 1 | e | No |
| 2 | l | No |
| 3 | l | Yes |
| 4 | o | Yes |
| 5 | w | Yes |
| 6 | o | Yes |
| 7 | r | No |
| 8 | l | No |
| 9 | d | No |

Method call:

```java
S.substring(3, 7);
```

**Final Output:**

```text
lowo
```

---

## Complexity Analysis

Let `k` represent the number of characters extracted.

- **Time Complexity:** O(k), where k = end - start.
- **Output Space:** O(k), for the newly created substring.

---

## Concepts Learned

- Java Strings
- String Indexing
- Zero-Based Indexing
- `substring()` Method
- `Scanner`
- `next()`
- `nextInt()`
- `println()`
- Inclusive and Exclusive Indexes
- String Manipulation
- Time and Space Complexity

---

## Key Takeaways

- Java String indexing starts at zero.
- `substring(start, end)` extracts characters beginning at `start`.
- The ending index is exclusive.
- The method returns a new String.
- A loop is unnecessary when using the built-in substring method.
- The extracted substring has a length of `end - start`.
