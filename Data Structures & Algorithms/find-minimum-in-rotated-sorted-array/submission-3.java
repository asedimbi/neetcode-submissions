/*
Find Minimum in Rotated Sorted Array

Invariant:
The minimum always lies within [l, r].

Compare nums[mid] against nums[r]:

1. nums[mid] > nums[r]:
   Rotation point must be to the right of mid.
   Eliminate mid and everything before it.
   l = mid + 1;

2. nums[mid] < nums[r]:
   The interval from mid to right is sorted.
   Minimum is at mid or somewhere to its left.
   r = mid;

Continue until l == r.
The remaining element is the minimum.

Time: O(log n)
Auxiliary space: O(1)
*/


class Solution {
    public int findMin(int[] nums) {

        int l = 0;
        int r = nums.length - 1;

        while (l < r) {

            int mid = l + (r - l) / 2;

            if (nums[mid] > nums[r]) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        return nums[l];
    }
}