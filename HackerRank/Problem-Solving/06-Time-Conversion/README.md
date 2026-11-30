
# Time Conversion

**Platform:** HackerRank  
**Problem Link:** [Time Conversion](https://www.hackerrank.com/challenges/time-conversion/problem)  
**Domain:** Algorithms – Warmup  
**Difficulty:** Easy  
**Language:** Python 3

---

## Problem Description

Given a time in 12-hour AM/PM format, convert it into 24-hour (military) time format.

The input time contains:

- Hours
- Minutes
- Seconds
- AM or PM indicator

The function must return the converted time as a string.

### Important Conversion Rules

1. 12:00:00 AM represents midnight and must become 00:00:00.
2. 12:00:00 PM represents noon and must remain 12:00:00.
3. For other PM hours, add 12 to the hour.
4. For other AM hours, keep the hour unchanged.

## Examples

### Example 1

**Input:**

```text
07:05:45PM
```

**Output:**

```text
19:05:45
```

**Explanation:**

The input is 7:05:45 PM.

Since it is PM and the hour is not 12, add 12 to the hour.

`7 + 12 = 19`

The converted time is `19:05:45`.

### Example 2

**Input:**

```text
12:01:00AM
```

**Output:**

```text
00:01:00
```

**Explanation:**

12 AM represents midnight.

Therefore, the hour is converted from 12 to 00.

### Example 3

**Input:**

```text
12:00:00PM
```

**Output:**

```text
12:00:00
```

**Explanation:**

12 PM represents noon, so the hour remains unchanged.

## Approach: String Slicing and Conditional Statements

The problem can be solved using Python string slicing, integer conversion, and conditional statements.

The main idea is to extract the hour and AM/PM indicator, apply the appropriate conversion rule, and preserve the minutes and seconds.

### Step 1: Extract AM or PM

```python
period = s[-2:]
```

The last two characters indicate whether the time is AM or PM.

For example:

```python
s = "07:05:45PM"
period = s[-2:]
```

Result:

`period = "PM"`

### Step 2: Extract the Hour

```python
hour = int(s[:2])
```

- `s[:2]` extracts the first two characters.
- `int()` converts the extracted string into an integer.

For example:

`int("07") = 7`

### Step 3: Handle AM

```python
if period == "AM":
    if hour == 12:
        hour = 0
```

If the time is AM and the hour is 12, replace it with 0.

Other AM hours remain unchanged.

### Step 4: Handle PM

```python
else:
    if hour != 12:
        hour += 12
```

If the time is PM and the hour is not 12, add 12.

The hour remains unchanged for 12 PM.

### Step 5: Return the Converted Time

```python
return f"{hour:02d}{s[2:8]}"
```

- `{hour:02d}` formats the hour using at least two digits, adding a leading zero when necessary.
- `s[2:8]` preserves the minutes and seconds, including the colons.
- The f-string combines both portions into the final time.

## Python Solution

```python
def timeConversion(s):

    period = s[-2:]
    hour = int(s[:2])

    if period == "AM":
        if hour == 12:
            hour = 0

    else:
        if hour != 12:
            hour += 12

    return f"{hour:02d}{s[2:8]}"
```

## Complete HackerRank Solution

```python
#!/bin/python3

import os

def timeConversion(s):

    period = s[-2:]
    hour = int(s[:2])

    if period == "AM":
        if hour == 12:
            hour = 0

    else:
        if hour != 12:
            hour += 12

    return f"{hour:02d}{s[2:8]}"


if __name__ == '__main__':
    fptr = open(os.environ['OUTPUT_PATH'], 'w')

    s = input()

    result = timeConversion(s)

    fptr.write(result + '\n')

    fptr.close()
```

## Code Explanation

### 1. Define the Function

```python
def timeConversion(s):
```

- `def` defines a function.
- `timeConversion` is the function name.
- `s` is the parameter that receives the time as a string.

### 2. Extract the Period

```python
period = s[-2:]
```

Extracts the last two characters of the string.

Possible values are `AM` and `PM`.

### 3. Extract and Convert the Hour

```python
hour = int(s[:2])
```

Extracts the first two characters and converts them into an integer.

This allows us to perform arithmetic operations on the hour.

### 4. Handle AM

```python
if period == "AM":
    if hour == 12:
        hour = 0
```

For midnight, 12 AM becomes 00.

For all other AM hours, the hour remains unchanged.

### 5. Handle PM

```python
else:
    if hour != 12:
        hour += 12
```

For PM hours other than 12, add 12.

For 12 PM, leave the hour unchanged.

### 6. Format the Hour

```python
f"{hour:02d}"
```

The `:02d` format specifier means:

- `d`: Display an integer.
- `2`: Minimum width of two digits.
- `0`: Add a leading zero when necessary.

Example:

```python
hour = 7
print(f"{hour:02d}")
```

Output:

```text
07
```

### 7. Preserve Minutes and Seconds

```python
s[2:8]
```

Extracts the minutes and seconds, including their separators.

For example:

```python
s = "07:05:45PM"
print(s[2:8])
```

Output:

```text
:05:45
```

### 8. Return the Result

```python
return f"{hour:02d}{s[2:8]}"
```

Combines the converted hour with the original minutes and seconds.

## Understanding Python String Slicing

The string `"07:05:45PM"` has the following index positions:

| Character | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 |
|---|---|---|---|---|---|---|---|---|---|---|
| Value | 0 | 7 | : | 0 | 5 | : | 4 | 5 | P | M |

Important slicing operations:

| Expression | Extracted Value | Purpose |
|---|---|---|
| `s[:2]` | `07` | Extracts the hour |
| `s[2:8]` | `:05:45` | Extracts minutes and seconds |
| `s[-2:]` | `PM` | Extracts the period |

The ending index in Python slicing is excluded.

## Dry Run – Example 1

**Input:**

```text
07:05:45PM
```

Initial values:

```python
period = s[-2:]
hour = int(s[:2])
```

Therefore:

```text
period = "PM"
hour = 7
```

The AM condition is false.

The PM condition executes:

```python
if hour != 12:
    hour += 12
```

Calculation:

`7 + 12 = 19`

Now:

```text
hour = 19
```

The final return statement:

```python
return f"{hour:02d}{s[2:8]}"
```

Combines:

```text
Hour: 19
Minutes and seconds: :05:45
```

**Final Output:**

```text
19:05:45
```

## Dry Run – Example 2

**Input:**

```text
12:01:00AM
```

Initial values:

```text
period = "AM"
hour = 12
```

The AM condition is true.

Next:

```python
if hour == 12:
    hour = 0
```

The hour becomes:

```text
hour = 0
```

The formatted hour becomes `00`.

**Final Output:**

```text
00:01:00
```

## Dry Run – Example 3

**Input:**

```text
12:00:00PM
```

Initial values:

```text
period = "PM"
hour = 12
```

The PM condition executes.

However:

```python
hour != 12
```

is false.

Therefore, no addition takes place.

The hour remains 12.

**Final Output:**

```text
12:00:00
```

## Time Conversion Reference

| 12-Hour Format | 24-Hour Format | Rule |
|---|---|---|
| 01:00:00AM | 01:00:00 | Keep unchanged |
| 07:05:45AM | 07:05:45 | Keep unchanged |
| 11:59:59AM | 11:59:59 | Keep unchanged |
| 12:00:00AM | 00:00:00 | Convert 12 to 00 |
| 01:00:00PM | 13:00:00 | Add 12 |
| 07:05:45PM | 19:05:45 | Add 12 |
| 11:59:59PM | 23:59:59 | Add 12 |
| 12:00:00PM | 12:00:00 | Keep unchanged |

## Complexity Analysis

**Time Complexity: O(1)**

The solution performs a fixed number of string slicing operations and conditional checks.

**Auxiliary Space Complexity: O(1)**

Only a fixed number of variables are used, and the time string has a fixed format.

## Edge Cases

- Morning time, such as `07:05:45AM`.
- Midnight, such as `12:01:00AM`.
- Afternoon time, such as `07:05:45PM`.
- Noon, such as `12:00:00PM`.
- The last minute of the day, `11:59:59PM`.
- The first second of the day, `12:00:00AM`.

## Key Concepts Learned

- Python Strings
- String indexing
- String slicing
- Negative indexing
- `int()` conversion
- Conditional statements (`if-else`)
- Equality operator (`==`)
- Inequality operator (`!=`)
- Addition assignment operator (`+=`)
- f-strings
- Number formatting (`:02d`)
- `return` statement
- 12-hour and 24-hour time conversion

## Key Takeaway

The important idea behind Time Conversion is to extract the hour and AM/PM indicator, apply the correct conversion rule, and preserve the minutes and seconds.

Remember the two special cases:

- 12 AM becomes 00.
- 12 PM remains 12.

For all other PM hours, add 12.

This solution achieves O(1) time complexity and O(1) auxiliary space.
