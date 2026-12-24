
# Java Currency Formatter

**Platform:** HackerRank  
**Track:** Java  
**Category:** Java – Localization  
**Difficulty:** Medium  
**Language:** Java  
**Problem:** [Java Currency Formatter](https://www.hackerrank.com/challenges/java-currency-formatter/problem)

## Problem Overview

The objective is to format a given double-precision monetary value according to the currency conventions of four countries: the United States, India, China, and France.

Use Java's `NumberFormat` class and its `getCurrencyInstance()` method to format the amount according to each country's locale.

India requires a custom Locale object using English as the language and India as the country.

Print the formatted amounts with their respective country names.

## Sample Input

```text
12324.134
```

## Sample Output

```text
US: $12,324.13
India: Rs.12,324.13
China: ￥12,324.13
France: 12 324,13 €
```

## Explanation

The given payment amount is:

`12324.134`

The same amount is formatted according to four different locales:

- United States: `$12,324.13`
- India: `Rs.12,324.13`
- China: `￥12,324.13`
- France: `12 324,13 €`

Each locale applies its own currency symbol, decimal separator, grouping separator, and symbol placement.

## Solution Approach

1. Read the monetary amount using `Scanner` and store it in a `double` variable.
2. Create a custom Indian Locale using `new Locale("en", "IN")`.
3. Use `NumberFormat.getCurrencyInstance()` to create currency formatters for the four countries.
4. Use `Locale.US` for the United States.
5. Use the custom Indian Locale for India.
6. Use `Locale.CHINA` for China.
7. Use `Locale.FRANCE` for France.
8. Call the `format()` method on each formatter to convert the payment into a currency-formatted string.
9. Print the four formatted values with their respective country labels.

## Java Solution

```java
import java.util.*;
import java.text.*;

public class Solution {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double payment = scanner.nextDouble();
        scanner.close();
        
        // Write your code here.
        Locale india = new Locale("en", "IN");

        NumberFormat usFormat = NumberFormat.getCurrencyInstance(Locale.US);
        NumberFormat indiaFormat = NumberFormat.getCurrencyInstance(india);
        NumberFormat chinaFormat = NumberFormat.getCurrencyInstance(Locale.CHINA);
        NumberFormat franceFormat = NumberFormat.getCurrencyInstance(Locale.FRANCE);

        String usPayment = usFormat.format(payment);
        String indiaPayment = indiaFormat.format(payment);
        String chinaPayment = chinaFormat.format(payment);
        String francePayment = franceFormat.format(payment);
        
        
        System.out.println("US: " + usPayment);
        System.out.println("India: " + indiaPayment);
        System.out.println("China: " + chinaPayment);
        System.out.println("France: " + francePayment);
    }
}
```

## Code Explanation

**1. Import the Required Packages**

```java
import java.util.*;
import java.text.*;
```

Imports the required Java utility and text classes.

- `java.util` provides Scanner and Locale.
- `java.text` provides NumberFormat.

**2. Read the Payment Amount**

```java
Scanner scanner = new Scanner(System.in);
double payment = scanner.nextDouble();
scanner.close();
```

Reads the monetary amount from standard input and stores it in a double variable.

**3. Create the Indian Locale**

```java
Locale india = new Locale("en", "IN");
```

Creates a custom Locale for India.

- `en` represents English.
- `IN` represents India.

**4. Create the Currency Formatters**

```java
NumberFormat usFormat = NumberFormat.getCurrencyInstance(Locale.US);
NumberFormat indiaFormat = NumberFormat.getCurrencyInstance(india);
NumberFormat chinaFormat = NumberFormat.getCurrencyInstance(Locale.CHINA);
NumberFormat franceFormat = NumberFormat.getCurrencyInstance(Locale.FRANCE);
```

Creates four currency formatters using the corresponding locales.

**5. Format the Payment**

```java
String usPayment = usFormat.format(payment);
String indiaPayment = indiaFormat.format(payment);
String chinaPayment = chinaFormat.format(payment);
String francePayment = franceFormat.format(payment);
```

Uses the `format()` method to convert the payment into a currency-formatted string for each country.

**6. Print the Formatted Results**

```java
System.out.println("US: " + usPayment);
System.out.println("India: " + indiaPayment);
System.out.println("China: " + chinaPayment);
System.out.println("France: " + francePayment);
```

Prints the four formatted currency values, each on a separate line.

## Dry Run

Sample Input:

```text
12324.134
```

Initial variable:

`payment = 12324.134`

The four currency formatters process the same payment.

| Country | Locale | Formatted Payment |
|---|---|---|
| United States | `Locale.US` | `$12,324.13` |
| India | `en_IN` | `Rs.12,324.13` |
| China | `Locale.CHINA` | `￥12,324.13` |
| France | `Locale.FRANCE` | `12 324,13 €` |

Final Output:

```text
US: $12,324.13
India: Rs.12,324.13
China: ￥12,324.13
France: 12 324,13 €
```

## Complexity Analysis

- **Time Complexity:** O(1) — a fixed number of currency formatting operations are performed.
- **Auxiliary Space:** O(1) — only a constant number of formatter and string variables are created.

## Concepts Learned

- Java Locale class
- `Locale.US`
- `Locale.CHINA`
- `Locale.FRANCE`
- Custom Locale objects
- `NumberFormat` class
- `getCurrencyInstance()` method
- `format()` method
- Currency formatting
- Decimal precision
- Scanner class
- Internationalization (i18n)
- String variables

## Key Takeaways

- `Locale` represents a particular language and geographical region.
- `NumberFormat` formats numbers according to regional conventions.
- `getCurrencyInstance()` creates a currency formatter for a given locale.
- `format()` converts a numerical amount into a formatted currency string.
- `new Locale("en", "IN")` creates an English-language Indian locale.
- Different countries use different currency symbols and number formatting conventions.
- Java's built-in formatting classes eliminate the need to manually format currency values.
