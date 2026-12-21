class Solution {
    private Boolean[][] memo;

    private boolean match(String s, String p, int i, int j) {

        // Return the previously calculated result
        if (memo[i][j] != null) {
            return memo[i][j];
        }

        boolean ans;

        // Base case: pattern has been completely processed
        if (j == p.length()) {
            ans = (i == s.length());
        }

        else {

            // Check whether the current characters match
            boolean firstMatch = i < s.length() &&
                    (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');

            // Check whether the next pattern character is '*'
            if (j + 1 < p.length() && p.charAt(j + 1) == '*') {

                // Option 1: Use zero occurrences
                // Option 2: Use one occurrence and continue matching
                ans = match(s, p, i, j + 2) ||
                      (firstMatch && match(s, p, i + 1, j));

            } else {

                // No '*': both characters must match
                ans = firstMatch && match(s, p, i + 1, j + 1);
            }
        }

        // Store the result
        memo[i][j] = ans;

        return ans;
    }
    public boolean isMatch(String s, String p) {
        memo = new Boolean[s.length() + 1][p.length() + 1];

        return match(s, p, 0, 0);
    }
}
