package com.ds.twopointers;

import java.util.Arrays;

/**
 * Sort Colors  (LeetCode #75) — Dutch National Flag Problem
 *
 * Given an array with values 0 (red), 1 (white), and 2 (blue),
 * sort them in-place without using a sort function.
 *
 * Pattern: Three pointers (extension of two pointers)
 *   - low  : boundary of the 0s region (everything left of low is 0)
 *   - mid  : current element being examined
 *   - high : boundary of the 2s region (everything right of high is 2)
 *
 *   nums[mid] == 0 → swap with low, low++, mid++
 *   nums[mid] == 1 → mid++ (already in correct place)
 *   nums[mid] == 2 → swap with high, high-- (don't advance mid, recheck)
 *
 * Time : O(n) — single pass
 * Space: O(1)
 */
public class SortColors {

    public void sortColors(int[] nums) {
        int low  = 0;
        int mid  = 0;
        int high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
                // don't increment mid — the swapped element needs checking
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i]  = nums[j];
        nums[j]  = temp;
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        SortColors sol = new SortColors();

        int[] n1 = {2, 0, 2, 1, 1, 0};
        sol.sortColors(n1);
        System.out.println(Arrays.toString(n1)); // [0, 0, 1, 1, 2, 2]

        int[] n2 = {2, 0, 1};
        sol.sortColors(n2);
        System.out.println(Arrays.toString(n2)); // [0, 1, 2]

        int[] n3 = {0};
        sol.sortColors(n3);
        System.out.println(Arrays.toString(n3)); // [0]

        int[] n4 = {1, 0, 0, 2, 1, 2, 0};
        sol.sortColors(n4);
        System.out.println(Arrays.toString(n4)); // [0, 0, 0, 1, 1, 2, 2]
    }
}
