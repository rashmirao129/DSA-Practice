class Solution {
    public static boolean isPalinArray(int[] arr) {
        // code here.
        for (int num : arr) {

                    if (!isPalindrome(num)) {
                        return false;
                    }
                }

                return true;
            }

            private static boolean isPalindrome(int num) {

                int original = num;
                long reversed = 0;

                while (num > 0) {

                    int digit = num % 10;

                    reversed = reversed * 10 + digit;

                    num = num / 10;
                }

                return original == reversed;
    }
}
