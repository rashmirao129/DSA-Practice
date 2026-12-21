
# Java End-of-File

**Platform:** HackerRank  
**Track:** Java  
**Category:** Introduction  
**Problem:** [Java End-of-file](https://www.hackerrank.com/challenges/java-end-of-file/problem)

## Problem Overview

The objective is to read an unknown number of input lines until the end of the input (EOF) is reached.

Each line must be printed with its corresponding line number, starting from 1.

## Solution Approach

1. Create a Scanner object to read standard input.
2. Initialize a line counter to 0.
3. Use `hasNextLine()` to check whether another input line is available.
4. Read the complete line using `nextLine()`.
5. Increment the line counter.
6. Print the line number followed by the original line.
7. Continue until EOF is reached.

## Java Solution

```java
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int lineNumber = 0;

        while (scanner.hasNextLine()) {

            String line = scanner.nextLine();

            lineNumber++;

            System.out.println(lineNumber + " " + line);
        }
    }
}
```

## Sample Input

```text
Hello world
I am a file
Read me until end-of-file.
```

## Sample Output

```text
1 Hello world
2 I am a file
3 Read me until end-of-file.
```

## Complexity Analysis

- **Time Complexity:** O(total input characters)
- **Auxiliary Space:** O(L), where L is the maximum length of an input line.

## Concepts Learned

- End Of File (EOF)
- Standard input (`System.in`)
- Scanner class
- `hasNextLine()`
- `nextLine()`
- While loop
- Line counting
- Standard output (`System.out`)
