class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();

        if (digits == null || digits.isEmpty()) {
            return result;
        }

        String[] phone = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        backtrack(digits, 0, new StringBuilder(), result, phone);

        return result;
    }

    private void backtrack(
        String digits,
        int index,
        StringBuilder current,
        List<String> result,
        String[] phone
    ) {

        // Base condition
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        // Get letters for the current digit
        String letters = phone[digits.charAt(index) - '0'];

        // Explore every possible letter
        for (int i = 0; i < letters.length(); i++) {

            current.append(letters.charAt(i));

            // Move to the next digit
            backtrack(digits, index + 1, current, result, phone);

            // Backtrack: remove the last selected letter
            current.deleteCharAt(current.length() - 1);
        }
    }
}
