package com.ds.twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Three Sum  (LeetCode #15)
 *
 * Given an integer array, return all triplets [nums[i], nums[j], nums[k]]
 * such that i != j != k and nums[i] + nums[j] + nums[k] == 0.
 * The solution set must not contain duplicate triplets.
 *
 * Pattern: Sort + fix one element + converging two pointers
 *   - Sort the array first
 *   - Fix nums[i], then use two pointers on the rest
 *   - Skip duplicates at every pointer to avoid duplicate triplets
 *
 * Time : O(n²) — sort O(n log n) + n × two-pointer O(n)
 * Space: O(1) excluding output
 */
public class ThreeSum {

    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {

            // Skip duplicate values for i
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            // Early exit: smallest possible sum is already > 0
            if (nums[i] > 0) break;

            int left  = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Skip duplicates for left and right
                    while (left < right && nums[left]  == nums[left  + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;

                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return result;
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        ThreeSum sol = new ThreeSum();

        // Test 1: standard case
        System.out.println(sol.threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
        // [[-1,-1,2],[-1,0,1]]

        // Test 2: no solution
        System.out.println(sol.threeSum(new int[]{0, 1, 1}));
        // []

        // Test 3: all zeros
        System.out.println(sol.threeSum(new int[]{0, 0, 0}));
        // [[0,0,0]]

        // Test 4: duplicates
        System.out.println(sol.threeSum(new int[]{-2, 0, 0, 2, 2}));
        // [[-2,0,2]]
    }
}
