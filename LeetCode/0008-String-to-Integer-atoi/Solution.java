class Solution {
    public int myAtoi(String s) {
        int n = s.length();
        int i = 0;

        // Step 1: Skip leading spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // Step 2: Determine the sign
        int sign = 1;

        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {

            if (s.charAt(i) == '-') {
                sign = -1;
            }

            i++;
        }

        // Step 3: Set the appropriate integer limit
        long limit = (sign == 1) ? 2147483647L : 2147483648L;

        long value = 0;

        // Step 4: Read digits and build the number
        while (i < n) {

            char ch = s.charAt(i);

            // Stop if the character is not a digit
            if (ch < '0' || ch > '9') {
                break;
            }

            int digit = ch - '0';

            // Step 5: Check for overflow before updating value
            if (value > (limit - digit) / 10) {

                return (sign == 1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            value = value * 10 + digit;

            i++;
        }

        // Step 6: Apply the sign and return the result
        return (int) (sign * value);
    }
}
