package com.ds.twopointers;

/**
 * Valid Palindrome  (LeetCode #125)
 *
 * A phrase is a palindrome if, after converting all uppercase letters
 * to lowercase and removing all non-alphanumeric characters, it reads
 * the same forward and backward.
 *
 * Pattern: Converging two pointers
 *   - Skip non-alphanumeric characters from both ends
 *   - Compare characters at left and right
 *   - Mismatch → not a palindrome
 *
 * Time : O(n)
 * Space: O(1)
 */
public class ValidPalindrome {

    public boolean isPalindrome(String s) {
        int left  = 0;
        int right = s.length() - 1;

        while (left < right) {

            // Skip non-alphanumeric from left
            while (left < right && !Character.isLetterOrDigit(s.charAt(left)))
                left++;

            // Skip non-alphanumeric from right
            while (left < right && !Character.isLetterOrDigit(s.charAt(right)))
                right--;

            // Compare (case-insensitive)
            if (Character.toLowerCase(s.charAt(left)) !=
                Character.toLowerCase(s.charAt(right)))
                return false;

            left++;
            right--;
        }

        return true;
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        ValidPalindrome sol = new ValidPalindrome();

        System.out.println(sol.isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(sol.isPalindrome("race a car"));                      // false
        System.out.println(sol.isPalindrome(" "));                               // true
        System.out.println(sol.isPalindrome("Was it a car or a cat I saw?"));    // true
        System.out.println(sol.isPalindrome("No lemon, no melon"));              // true
    }
}
