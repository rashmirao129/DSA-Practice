
# Java Date and Time

**Platform:** HackerRank  
**Track:** Java  
**Category:** Date and Time  
**Language:** Java 15  
**Problem:** [Java Date and Time](https://www.hackerrank.com/challenges/java-date-and-time/problem)

## Problem Overview

The objective is to determine the day of the week for a given date using Java's Calendar class.

Given three integers representing the month, day, and year, return the corresponding weekday in uppercase letters.

The output must contain the full weekday name, such as `MONDAY`, `TUESDAY`, or `WEDNESDAY`.

## Sample Input

```text
08 05 2015
```

## Sample Output

```text
WEDNESDAY
```

## Explanation

The given date is August 5, 2015.

The Calendar class identifies the day of the week as Wednesday.

Converting the result to uppercase produces:

`WEDNESDAY`

## Solution Approach

1. Create a Calendar object using `Calendar.getInstance()`.
2. Set the given year, month, and day using `calendar.set()`.
3. Subtract one from the month because Java Calendar uses zero-based month indexing.
4. Retrieve the weekday using `Calendar.DAY_OF_WEEK`.
5. Use `Calendar.LONG` to obtain the complete weekday name.
6. Specify `Locale.US` to obtain the weekday name in English.
7. Convert the result to uppercase using `toUpperCase()`.
8. Return the formatted weekday name.

## Java Solution

```java
import java.io.*;
import java.util.*;

class Result {

    public static String findDay(int month, int day, int year) {

        Calendar calendar = Calendar.getInstance();

        calendar.set(year, month - 1, day);

        return calendar.getDisplayName(
            Calendar.DAY_OF_WEEK,
            Calendar.LONG,
            Locale.US
        ).toUpperCase(Locale.US);
    }
}

public class Solution {

    public static void main(String[] args) throws IOException {

        BufferedReader bufferedReader =
            new BufferedReader(new InputStreamReader(System.in));

        BufferedWriter bufferedWriter =
            new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] firstMultipleInput =
            bufferedReader.readLine().trim().split("\\s+");

        int month = Integer.parseInt(firstMultipleInput[0]);
        int day = Integer.parseInt(firstMultipleInput[1]);
        int year = Integer.parseInt(firstMultipleInput[2]);

        String res = Result.findDay(month, day, year);

        bufferedWriter.write(res);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
```

## Code Explanation

**1. Import the Required Packages**

```java
import java.io.*;
import java.util.*;
```

Imports Java input/output classes and utility classes, including Calendar and Locale.

**2. Define the findDay Method**

```java
public static String findDay(int month, int day, int year)
```

Defines a method that accepts the month, day, and year and returns the weekday as a string.

**3. Create a Calendar Object**

```java
Calendar calendar = Calendar.getInstance();
```

Creates a Calendar instance to work with the given date.

**4. Set the Date**

```java
calendar.set(year, month - 1, day);
```

Sets the year, month, and day.

The month is reduced by one because Calendar uses zero-based month indexing.

**5. Retrieve the Weekday Name**

```java
calendar.getDisplayName(
    Calendar.DAY_OF_WEEK,
    Calendar.LONG,
    Locale.US
);
```

Retrieves the full English weekday name.

- `Calendar.DAY_OF_WEEK` identifies the weekday field.
- `Calendar.LONG` requests the complete weekday name.
- `Locale.US` specifies English formatting.

**6. Convert the Result to Uppercase**

```java
.toUpperCase(Locale.US);
```

Converts the weekday name into uppercase letters as required by the challenge.

**7. Return the Result**

The formatted weekday name is returned from the `findDay()` method.

## Dry Run

Input:

```text
08 05 2015
```

Initial values:

- `month = 8`
- `day = 5`
- `year = 2015`

Calendar receives:

```java
calendar.set(2015, 7, 5);
```

The month value `7` represents August.

The Calendar identifies the weekday as:

`Wednesday`

After uppercase conversion:

`WEDNESDAY`

Final Output:

```text
WEDNESDAY
```

## Complexity Analysis

- **Time Complexity:** O(1) — a fixed number of date operations are performed.
- **Auxiliary Space:** O(1) — only a constant amount of additional memory is used.

## Concepts Learned

- Java Calendar class
- `Calendar.getInstance()`
- `Calendar.set()`
- `Calendar.DAY_OF_WEEK`
- `Calendar.LONG`
- Locale and localization
- `Locale.US`
- `toUpperCase()`
- Date and time handling
- Zero-based month indexing
- `BufferedReader`
- `BufferedWriter`
- `Integer.parseInt()`

## Key Takeaways

- Java's Calendar class helps work with dates and weekdays.
- Calendar months start from zero, so subtract one from the normal month number.
- `Calendar.DAY_OF_WEEK` identifies the weekday.
- `Calendar.LONG` retrieves the complete weekday name.
- `Locale.US` provides English weekday names.
- `toUpperCase()` converts the result into uppercase letters.
- Built-in date APIs eliminate the need for manually calculating weekdays.
