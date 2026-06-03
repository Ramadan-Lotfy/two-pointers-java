package com.ds.twopointers;

/**
 * Remove Duplicates from Sorted Array  (LeetCode #26)
 *
 * Given a sorted integer array, remove duplicates in-place such that
 * each unique element appears only once. Return the count of unique elements.
 *
 * Pattern: Same-direction two pointers (slow & fast)
 *   - slow: points to the last confirmed unique position
 *   - fast: scans ahead looking for new unique values
 *   - When fast finds a new unique value, copy it to slow+1
 *
 * Time : O(n)
 * Space: O(1)
 */
public class RemoveDuplicates {

    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int slow = 0; // last confirmed unique position

        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow]) {
                slow++;
                nums[slow] = nums[fast]; // place unique value after slow
            }
            // if duplicate → fast keeps moving, slow stays
        }

        return slow + 1; // length of unique section
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        RemoveDuplicates sol = new RemoveDuplicates();

        int[] nums1 = {1, 1, 2};
        int k1 = sol.removeDuplicates(nums1);
        System.out.println("k=" + k1 + " array=" + java.util.Arrays.toString(java.util.Arrays.copyOf(nums1, k1)));
        // k=2 array=[1, 2]

        int[] nums2 = {0,0,1,1,1,2,2,3,3,4};
        int k2 = sol.removeDuplicates(nums2);
        System.out.println("k=" + k2 + " array=" + java.util.Arrays.toString(java.util.Arrays.copyOf(nums2, k2)));
        // k=5 array=[0, 1, 2, 3, 4]

        int[] nums3 = {1, 2, 3};
        int k3 = sol.removeDuplicates(nums3);
        System.out.println("k=" + k3 + " array=" + java.util.Arrays.toString(java.util.Arrays.copyOf(nums3, k3)));
        // k=3 array=[1, 2, 3]
    }
}
