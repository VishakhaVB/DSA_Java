class Solution {
    public boolean isPalindrome(int x) {

        // Negative numbers are not palindromes
        if (x < 0) {
            return false;
        }

        // Numbers ending in 0 cannot be palindromes,
        // except 0 itself
        if (x % 10 == 0 && x != 0) {
            return false;
        }

        int reversedHalf = 0;

        // Reverse only half of the number
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x = x / 10;
        }

        // Even number of digits: x == reversedHalf
        // Odd number of digits: ignore middle digit
        return x == reversedHalf || x == reversedHalf / 10;
    }
}