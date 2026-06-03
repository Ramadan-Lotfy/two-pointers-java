package com.ds.twopointers;

/**
 * Trapping Rain Water  (LeetCode #42)
 *
 * Given an elevation map represented by an array of non-negative integers,
 * compute how much water it can trap after raining.
 *
 * Pattern: Converging two pointers with prefix max tracking
 *   - leftMax:  max height seen so far from the left
 *   - rightMax: max height seen so far from the right
 *   - Water at position i = min(leftMax, rightMax) - height[i]
 *   - Process whichever side has the smaller max (guaranteed lower bound)
 *
 * Time : O(n)
 * Space: O(1)
 */
public class TrappingRainWater {

    public int trap(int[] height) {
        int left     = 0;
        int right    = height.length - 1;
        int leftMax  = 0;
        int rightMax = 0;
        int water    = 0;

        while (left < right) {

            if (height[left] < height[right]) {
                // Left side is the bottleneck
                if (height[left] >= leftMax)
                    leftMax = height[left];       // update max
                else
                    water += leftMax - height[left]; // trap water
                left++;

            } else {
                // Right side is the bottleneck
                if (height[right] >= rightMax)
                    rightMax = height[right];        // update max
                else
                    water += rightMax - height[right]; // trap water
                right--;
            }
        }

        return water;
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        TrappingRainWater sol = new TrappingRainWater();

        System.out.println(sol.trap(new int[]{0,1,0,2,1,0,1,3,2,1,2,1})); // 6
        System.out.println(sol.trap(new int[]{4,2,0,3,2,5}));              // 9
        System.out.println(sol.trap(new int[]{1,0,1}));                    // 1
        System.out.println(sol.trap(new int[]{3,0,2,0,4}));                // 7
        System.out.println(sol.trap(new int[]{1,2,3,4,5}));                // 0 (no trapping)
    }
}
