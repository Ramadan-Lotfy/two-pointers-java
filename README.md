# Two Pointers Patterns in Java

A clean, well-documented collection of the most important two-pointer patterns in Java — built while working through coding interview preparation.

Every file is self-contained, runnable, and includes inline explanations of the algorithm, the decision logic at each step, complexity analysis, and full test cases.

---

## Table of Contents

- [What is Two Pointers?](#what-is-two-pointers)
- [The Three Flavors](#the-three-flavors)
- [Java Template](#java-template)
- [Problems](#problems)
  - [1. Two Sum II — Sorted Array](#1-two-sum-ii--sorted-array)
  - [2. Valid Palindrome](#2-valid-palindrome)
  - [3. Three Sum](#3-three-sum)
  - [4. Container With Most Water](#4-container-with-most-water)
  - [5. Remove Duplicates from Sorted Array](#5-remove-duplicates-from-sorted-array)
  - [6. Merge Sorted Array](#6-merge-sorted-array)
  - [7. Trapping Rain Water](#7-trapping-rain-water)
  - [8. Sort Colors (Dutch National Flag)](#8-sort-colors-dutch-national-flag)
- [Complexity Summary](#complexity-summary)
- [Signal Phrases](#signal-phrases)
- [Running the Code](#running-the-code)

---

## What is Two Pointers?

Two pointers is a technique where you maintain two indices that move through a data structure. Instead of checking every pair of elements with nested loops (O(n²)), you eliminate entire swaths of candidates with each step — achieving O(n).

**Why it works:** sorted order (or the structure of the problem) lets you make a **guaranteed binary decision** at every step. Move left, or move right. No backtracking. No wasted comparisons.

---

## The Three Flavors

### Flavor 1 — Converging (opposite ends)

```
[1, 3, 5, 7, 9]
 L           R
    →       ←
```

```java
int left = 0, right = nums.length - 1;
while (left < right) {
    if (condition_left) left++;
    else                right--;
}
```

Use when: finding a pair, checking symmetry, maximizing area.

---

### Flavor 2 — Same direction (slow & fast)

```
[a, b, b, c, d]
 S  F→
```

```java
int slow = 0;
for (int fast = 1; fast < nums.length; fast++) {
    if (nums[fast] != nums[slow]) {
        slow++;
        nums[slow] = nums[fast];
    }
}
```

Use when: removing duplicates, partitioning, in-place modification.

---

### Flavor 3 — Two lists (parallel)

```
list A: [1, 4, 7]
         i→
list B: [2, 5, 8]
         j→
```

```java
int i = 0, j = 0;
while (i < a.length && j < b.length) {
    if (a[i] < b[j]) i++;
    else              j++;
}
```

Use when: merging, intersecting, or comparing two sorted sequences.

---

## Java Template

```java
// Flavor 1: Converging
public int converging(int[] nums, int target) {
    int left = 0, right = nums.length - 1;
    while (left < right) {
        int val = compute(nums[left], nums[right]);
        if      (val == target) return result;
        else if (val < target)  left++;
        else                    right--;
    }
    return -1;
}

// Flavor 2: Same direction
public int sameDirection(int[] nums) {
    int slow = 0;
    for (int fast = 0; fast < nums.length; fast++) {
        if (isValid(nums[fast], nums[slow])) {
            nums[++slow] = nums[fast];
        }
    }
    return slow + 1;
}

// Flavor 3: Two lists
public void twoLists(int[] a, int[] b) {
    int i = 0, j = 0;
    while (i < a.length && j < b.length) {
        if      (a[i] < b[j]) process(a[i++]);
        else if (a[i] > b[j]) process(b[j++]);
        else                  { processMatch(a[i], b[j]); i++; j++; }
    }
}
```

---

## Problems

### 1. Two Sum II — Sorted Array

**File:** [`src/com.dsa.twopointers/TwoSumSorted.java`](two-pointers-java/src/com/ds/twopointers/TwoSumSorted.java)
**LeetCode:** [#167](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
**Pattern:** Converging
**Difficulty:** Medium

```
nums = [2, 7, 11, 15]   target = 9

L=2, R=15  sum=17 > 9  → R--
L=2, R=11  sum=13 > 9  → R--
L=2, R=7   sum=9  == 9 → return [1, 2] ✓
```

| Time | Space |
|------|-------|
| O(n) | O(1) |

---

### 2. Valid Palindrome

**File:** [`src/com.dsa.twopointers/ValidPalindrome.java`](two-pointers-java/src/com/ds/twopointers/ValidPalindrome.java)
**LeetCode:** [#125](https://leetcode.com/problems/valid-palindrome/)
**Pattern:** Converging (with character skipping)
**Difficulty:** Easy

```
s = "A man, a plan, a canal: Panama"

After cleaning: "amanaplanacanalpanama"

L=a, R=a ✓  L=m, R=m ✓  L=a, R=a ✓  ... → true
```

Key detail: skip non-alphanumeric characters at both pointers before comparing.

| Time | Space |
|------|-------|
| O(n) | O(1) |

---

### 3. Three Sum

**File:** [`src/com.dsa.twopointers/ThreeSum.java`](two-pointers-java/src/com/ds/twopointers/ThreeSum.java)
**LeetCode:** [#15](https://leetcode.com/problems/3sum/)
**Pattern:** Sort + fix one + converging two pointers
**Difficulty:** Medium

```
nums = [-1, 0, 1, 2, -1, -4]

After sort: [-4, -1, -1, 0, 1, 2]

Fix i=-4: two-pointer on rest → no triplet
Fix i=-1: L=0, R=2  sum=0 ✓ → [-1,0,1] found... → [-1,-1,2] found
Fix i=0:  L=1, R=2  sum=3 > 0 → R-- → L==R, exit
```

Critical: skip duplicate values at all three pointers to avoid duplicate triplets.

| Time  | Space |
|-------|-------|
| O(n²) | O(1) excluding output |

---

### 4. Container With Most Water

**File:** [`src/com.dsa.twopointers/ContainerWithMostWater.java`](two-pointers-java/src/com/ds/twopointers/ContainerWithMostWater.java)
**LeetCode:** [#11](https://leetcode.com/problems/container-with-most-water/)
**Pattern:** Converging
**Difficulty:** Medium

```
height = [1, 8, 6, 2, 5, 4, 8, 3, 7]

area = min(height[L], height[R]) × (R - L)

Always move the pointer with the SMALLER height:
  keeping it can never improve the area (width decreases, height stays bounded)
  moving it might find a taller line
```

| Time | Space |
|------|-------|
| O(n) | O(1) |

---

### 5. Remove Duplicates from Sorted Array

**File:** [`src/com.dsa.twopointers/RemoveDuplicates.java`](two-pointers-java/src/com/ds/twopointers/RemoveDuplicates.java)
**LeetCode:** [#26](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
**Pattern:** Same direction (slow & fast)
**Difficulty:** Easy

```
nums = [0, 0, 1, 1, 1, 2, 2, 3, 3, 4]

slow=0                           (last confirmed unique)
fast scans → new unique? copy to slow+1, slow++

Result: [0, 1, 2, 3, 4, ...]  k=5
```

| Time | Space |
|------|-------|
| O(n) | O(1) |

---

### 6. Merge Sorted Array

**File:** [`src/com.dsa.twopointers/MergeSortedArrays.java`](two-pointers-java/src/com/ds/twopointers/MergeSortedArrays.java)
**LeetCode:** [#88](https://leetcode.com/problems/merge-sorted-array/)
**Pattern:** Two lists — pointers from the END
**Difficulty:** Easy

```
nums1 = [1,2,3,0,0,0]  m=3
nums2 = [2,5,6]         n=3

Fill from the RIGHT to avoid overwriting unprocessed elements:
  p1=3 (last real), p2=6 (last), p=m+n-1=5

  nums1[p1]=3 < nums2[p2]=6 → place 6 at p=5, p2--
  nums1[p1]=3 < nums2[p2]=5 → place 5 at p=4, p2--
  nums1[p1]=3 > nums2[p2]=2 → place 3 at p=3, p1--
  ... → [1,2,2,3,5,6]
```

| Time    | Space |
|---------|-------|
| O(m+n)  | O(1) |

---

### 7. Trapping Rain Water

**File:** [`src/com.dsa.twopointers/TrappingRainWater.java`](two-pointers-java/src/com/ds/twopointers/TrappingRainWater.java)
**LeetCode:** [#42](https://leetcode.com/problems/trapping-rain-water/)
**Pattern:** Converging with prefix max tracking
**Difficulty:** Hard

```
height = [0,1,0,2,1,0,1,3,2,1,2,1]   answer = 6

water at i = min(leftMax, rightMax) - height[i]

Process whichever side has the smaller max:
  that side's max is the guaranteed bottleneck
  the other side can only be equal or greater
```

| Time | Space |
|------|-------|
| O(n) | O(1) |

---

### 8. Sort Colors (Dutch National Flag)

**File:** [`src/com.dsa.twopointers/SortColors.java`](two-pointers-java/src/com/ds/twopointers/SortColors.java)
**LeetCode:** [#75](https://leetcode.com/problems/sort-colors/)
**Pattern:** Three pointers (extension of two pointers)
**Difficulty:** Medium

```
nums = [2, 0, 2, 1, 1, 0]

Three pointers: low=0, mid=0, high=5

  nums[mid]=2 → swap(mid,high), high--   → [0,0,2,1,1,2]
  nums[mid]=0 → swap(low,mid), low++, mid++ → [0,0,2,1,1,2]
  ...
  Result: [0,0,1,1,2,2]
```

Key: when swapping with `high`, don't increment `mid` — the swapped element hasn't been examined yet.

| Time | Space |
|------|-------|
| O(n) | O(1) |

---

## Complexity Summary

| Problem | Flavor | Time | Space | LeetCode |
|---------|--------|------|-------|----------|
| Two Sum II | Converging | O(n) | O(1) | #167 |
| Valid Palindrome | Converging | O(n) | O(1) | #125 |
| Three Sum | Sort + converging | O(n²) | O(1) | #15 |
| Container With Most Water | Converging | O(n) | O(1) | #11 |
| Remove Duplicates | Same direction | O(n) | O(1) | #26 |
| Merge Sorted Array | Two lists (from end) | O(m+n) | O(1) | #88 |
| Trapping Rain Water | Converging + max | O(n) | O(1) | #42 |
| Sort Colors | Three pointers | O(n) | O(1) | #75 |

---

## Signal Phrases

When you see these phrases → reach for two pointers:

```
"find a pair / triplet that sums to target"
"is this string / array a palindrome?"
"remove duplicates in place"
"partition array around a pivot"
"container / bar chart with most water"
"merge two sorted arrays / lists"
"trap rainwater"
"sort 0s, 1s, and 2s"
"find intersection of two sorted arrays"
```

---

## Running the Code

Each file has a `main` method with test cases. To run any file:

```bash
# Compile all
javac -d out src/com.dsa.twopointers/*.java

# Run individual class
java -cp out com.ds.twopointers.TwoSumSorted
java -cp out com.ds.twopointers.ValidPalindrome
java -cp out com.ds.twopointers.ThreeSum
java -cp out com.ds.twopointers.ContainerWithMostWater
java -cp out com.ds.twopointers.RemoveDuplicates
java -cp out com.ds.twopointers.MergeSortedArrays
java -cp out com.ds.twopointers.TrappingRainWater
java -cp out com.ds.twopointers.SortColors
```

Or open in IntelliJ IDEA / VS Code and run each file directly.

---

## Related Patterns

- [Sliding Window](../sliding-window/) — same-direction two pointers with a maintained window
- [Binary Search](../binary-search/) — sorted array prerequisite overlaps with two pointers
- [Linked Lists](../linked-lists/) — slow/fast pointer technique for cycle detection and midpoint
- [Heaps](../heaps/) — when you need more than min/max from a window

---

*Built while working through coding interview patterns in Java. Problems sourced from LeetCode.*
