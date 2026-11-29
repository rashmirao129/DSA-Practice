class Solution {
    public String convert(String s, int numRows) {
          // Handle special cases
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        // Create one StringBuilder for each row
        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean goingDown = false;

        // Place each character into its appropriate row
        for (int i = 0; i < s.length(); i++) {

            char currentChar = s.charAt(i);

            rows[currentRow].append(currentChar);

            // Reverse direction at the first and last rows
            if (currentRow == 0 || currentRow == numRows - 1) {
                goingDown = !goingDown;
            }

            // Move to the next row
            currentRow += goingDown ? 1 : -1;
        }

        // Combine all rows
        StringBuilder result = new StringBuilder();

        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }
}
