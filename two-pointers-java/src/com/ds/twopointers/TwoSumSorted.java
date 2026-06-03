package com.ds.twopointers;

import java.util.Arrays;

/**
 * Two Sum II - Input Array Is Sorted  (LeetCode #167)
 *
 * Given a 1-indexed sorted array of integers, find two numbers
 * that add up to a specific target. Return their indices.
 *
 * Pattern: Converging two pointers
 *   - left starts at index 0, right at index n-1
 *   - sum < target → left++ (need bigger number)
 *   - sum > target → right-- (need smaller number)
 *   - sum == target → found!
 *
 * Time : O(n)
 * Space: O(1)
 */
public class TwoSumSorted {

    public int[] twoSum(int[] numbers, int target) {
        int left  = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target)
                return new int[]{left + 1, right + 1}; // 1-indexed
            else if (sum < target)
                left++;
            else
                right--;
        }

        return new int[]{-1, -1}; // no solution found
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        TwoSumSorted sol = new TwoSumSorted();

        // Test 1: basic case
        System.out.println(Arrays.toString(sol.twoSum(new int[]{2,7,11,15}, 9)));   // [1, 2]

        // Test 2: adjacent elements
        System.out.println(Arrays.toString(sol.twoSum(new int[]{2,3,4}, 6)));       // [1, 3]

        // Test 3: negative numbers
        System.out.println(Arrays.toString(sol.twoSum(new int[]{-1,0}, -1)));       // [1, 2]

        // Test 4: large array
        System.out.println(Arrays.toString(sol.twoSum(new int[]{1,2,3,4,5,6,7,8,9,10}, 17))); // [8, 9]
    }
}
