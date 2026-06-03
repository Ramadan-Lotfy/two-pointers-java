package com.ds.twopointers;

import java.util.Arrays;

/**
 * Merge Sorted Array  (LeetCode #88)
 *
 * Given two sorted integer arrays nums1 and nums2, merge nums2 into
 * nums1 in-place. nums1 has enough space at the end for nums2's elements.
 *
 * Pattern: Two lists — pointers from the END (to avoid overwriting)
 *   - p1 starts at the last real element of nums1 (m-1)
 *   - p2 starts at the last element of nums2 (n-1)
 *   - p  starts at the last slot of nums1 (m+n-1)
 *   - Always place the larger of nums1[p1] and nums2[p2] at position p
 *
 * Time : O(m+n)
 * Space: O(1)
 */
public class MergeSortedArrays {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;       // last real element of nums1
        int p2 = n - 1;       // last element of nums2
        int p  = m + n - 1;   // last position in nums1

        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p--] = nums1[p1--]; // place nums1's larger element
            } else {
                nums1[p--] = nums2[p2--]; // place nums2's larger element
            }
        }

        // If nums2 still has elements, copy them
        // (nums1's remaining elements are already in place)
        while (p2 >= 0)
            nums1[p--] = nums2[p2--];
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        MergeSortedArrays sol = new MergeSortedArrays();

        // Test 1: standard case
        int[] n1 = {1,2,3,0,0,0};
        sol.merge(n1, 3, new int[]{2,5,6}, 3);
        System.out.println(Arrays.toString(n1)); // [1,2,2,3,5,6]

        // Test 2: nums2 only
        int[] n2 = {0};
        sol.merge(n2, 0, new int[]{1}, 1);
        System.out.println(Arrays.toString(n2)); // [1]

        // Test 3: nums1 only (nums2 empty)
        int[] n3 = {1};
        sol.merge(n3, 1, new int[]{}, 0);
        System.out.println(Arrays.toString(n3)); // [1]

        // Test 4: interleaving
        int[] n4 = {1,3,5,0,0,0};
        sol.merge(n4, 3, new int[]{2,4,6}, 3);
        System.out.println(Arrays.toString(n4)); // [1,2,3,4,5,6]
    }
}
