
# Apple and Orange

**Platform:** HackerRank  
**Track:** Problem Solving  
**Category:** Implementation  
**Difficulty:** Easy  
**Language:** Python 3 (PyPy 3)  
**Problem:** [Apple and Orange](https://www.hackerrank.com/challenges/apple-and-orange/problem)

## Problem Overview

The objective is to determine how many apples and oranges land on Sam's house.

The house is located between two points, represented by `s` and `t`.

The apple tree is located at position `a`, and the orange tree is located at position `b`.

Each fruit has a distance representing how far it falls from its respective tree.

Calculate the landing position of each fruit and count how many fall within the inclusive house range `[s, t]`.

Print the number of apples first, followed by the number of oranges, each on a separate line.

## Input Format

- The first line contains two integers `s` and `t`, representing the starting and ending positions of the house.
- The second line contains two integers `a` and `b`, representing the positions of the apple and orange trees.
- The third line contains two integers `m` and `n`, representing the number of apples and oranges.
- The fourth line contains `m` integers representing the distances at which the apples fall.
- The fifth line contains `n` integers representing the distances at which the oranges fall.

## Sample Input

```text
7 11
5 15
3 2
-2 2 1
5 -6
```

## Sample Output

```text
1
1
```

## Explanation

House boundaries:

- Starting position: `s = 7`
- Ending position: `t = 11`

Tree positions:

- Apple tree: `a = 5`
- Orange tree: `b = 15`

**Apple landing positions:**

| Apple Distance | Calculation | Landing Position | On House? |
|---:|---|---:|---|
| -2 | 5 + (-2) | 3 | No |
| 2 | 5 + 2 | 7 | Yes |
| 1 | 5 + 1 | 6 | No |

One apple lands on the house.

**Orange landing positions:**

| Orange Distance | Calculation | Landing Position | On House? |
|---:|---|---:|---|
| 5 | 15 + 5 | 20 | No |
| -6 | 15 + (-6) | 9 | Yes |

One orange lands on the house.

Therefore, the output is:

```text
1
1
```

## Solution Approach

1. Initialize two counters, `apple_count` and `orange_count`, to zero.
2. Iterate through the apple distances using a `for` loop.
3. Calculate each apple's landing position by adding its distance to the apple tree's position.
4. Check whether the landing position falls within the inclusive house range using `s <= position <= t`.
5. Increment the apple counter when the condition is satisfied.
6. Repeat the same process for oranges using the orange tree's position.
7. Print the apple count and orange count on separate lines.

## Python Solution

```python
#!/bin/python3

def countApplesAndOranges(s, t, a, b, apples, oranges):
    apple_count = 0
    orange_count = 0

    for distance in apples:
        position = a + distance

        if s <= position <= t:
            apple_count += 1

    for distance in oranges:
        position = b + distance

        if s <= position <= t:
            orange_count += 1

    print(apple_count)
    print(orange_count)


if __name__ == '__main__':
    first_multiple_input = input().rstrip().split()

    s = int(first_multiple_input[0])
    t = int(first_multiple_input[1])

    second_multiple_input = input().rstrip().split()

    a = int(second_multiple_input[0])
    b = int(second_multiple_input[1])

    third_multiple_input = input().rstrip().split()

    m = int(third_multiple_input[0])
    n = int(third_multiple_input[1])

    apples = list(map(int, input().rstrip().split()))
    oranges = list(map(int, input().rstrip().split()))

    countApplesAndOranges(s, t, a, b, apples, oranges)
```

## Code Explanation

**1. Define the Function**

```python
def countApplesAndOranges(s, t, a, b, apples, oranges):
```

Defines a function that receives the house boundaries, tree positions, and fruit distance arrays.

**2. Initialize Counters**

```python
apple_count = 0
orange_count = 0
```

Creates separate counters for apples and oranges that land on the house.

**3. Iterate Through Apples**

```python
for distance in apples:
```

Uses a `for` loop to visit each apple's fall distance.

**4. Calculate Apple Landing Position**

```python
position = a + distance
```

Adds the apple's fall distance to the apple tree's position.

**5. Check the House Boundaries**

```python
if s <= position <= t:
    apple_count += 1
```

Checks whether the apple lands within the inclusive house range.

If the condition is true, the apple counter increases by one.

**6. Iterate Through Oranges**

```python
for distance in oranges:
```

Visits each orange's fall distance.

**7. Calculate Orange Landing Position**

```python
position = b + distance
```

Adds the orange's fall distance to the orange tree's position.

**8. Count Oranges Landing on the House**

```python
if s <= position <= t:
    orange_count += 1
```

Increases the orange counter when an orange lands within the house boundaries.

**9. Print the Results**

```python
print(apple_count)
print(orange_count)
```

Prints the number of apples and oranges that land on the house, each on a separate line.

## Dry Run

Sample Input:

```text
7 11
5 15
3 2
-2 2 1
5 -6
```

Initial values:

- `s = 7`
- `t = 11`
- `a = 5`
- `b = 15`
- `apple_count = 0`
- `orange_count = 0`

**Apple Calculations**

| Distance | Landing Position | Condition | Count |
|---:|---:|---|---:|
| -2 | 3 | 7 <= 3 <= 11 | 0 |
| 2 | 7 | 7 <= 7 <= 11 | 1 |
| 1 | 6 | 7 <= 6 <= 11 | 1 |

**Orange Calculations**

| Distance | Landing Position | Condition | Count |
|---:|---:|---|---:|
| 5 | 20 | 7 <= 20 <= 11 | 0 |
| -6 | 9 | 7 <= 9 <= 11 | 1 |

Final Output:

```text
1
1
```

## Complexity Analysis

- **Time Complexity:** O(m + n) — each apple and orange is processed exactly once.
- **Auxiliary Space:** O(1) — only a constant number of additional variables are used, excluding the input arrays.

## Concepts Learned

- Python functions
- Function parameters
- Lists and arrays
- `for` loops
- Arithmetic addition
- Positive and negative numbers
- Conditional statements (`if`)
- Chained comparisons
- Increment operators (`+=`)
- Input handling
- `map()` function
- Integer conversion using `int()`
- Time and space complexity

## Key Takeaways

- A fruit's landing position is calculated by adding its distance to its tree's position.
- Negative distances move fruits to the left, while positive distances move them to the right.
- The house boundaries are inclusive.
- Separate counters help track apples and oranges independently.
- Two simple loops are sufficient to process all fruits.
- The solution takes O(m + n) time and O(1) auxiliary space, excluding input arrays.
