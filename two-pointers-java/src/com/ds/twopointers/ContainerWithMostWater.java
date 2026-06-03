package com.ds.twopointers;

/**
 * Container With Most Water  (LeetCode #11)
 *
 * Given n vertical lines where height[i] is the height of line i,
 * find two lines that together with the x-axis form a container
 * that holds the most water.
 *
 * Pattern: Converging two pointers
 *   - Area = min(height[left], height[right]) * (right - left)
 *   - Always move the pointer with the SMALLER height
 *     (moving the taller one can only decrease or maintain area)
 *
 * Time : O(n)
 * Space: O(1)
 */
public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        int left    = 0;
        int right   = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int h    = Math.min(height[left], height[right]);
            int w    = right - left;
            int area = h * w;

            maxArea = Math.max(maxArea, area);

            // Move the pointer with smaller height
            // (keeping the taller one might find a better pair)
            if (height[left] < height[right])
                left++;
            else
                right--;
        }

        return maxArea;
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        ContainerWithMostWater sol = new ContainerWithMostWater();

        System.out.println(sol.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7})); // 49
        System.out.println(sol.maxArea(new int[]{1, 1}));                        // 1
        System.out.println(sol.maxArea(new int[]{4, 3, 2, 1, 4}));              // 16
        System.out.println(sol.maxArea(new int[]{1, 2, 1}));                    // 2
    }
}
