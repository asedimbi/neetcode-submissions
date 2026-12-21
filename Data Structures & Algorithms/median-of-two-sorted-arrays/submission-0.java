class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Always perform binary search on the smaller array.
        // This keeps the partition indices valid in both arrays
        // and minimizes the search space.
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int total = m + n;

        // Number of elements required in the combined left partition.
        // For odd lengths, the left partition gets one extra element.
        int half = (total + 1) / 2;

        // We are searching for a partition, NOT an element.
        // There are m + 1 possible partition positions.
        int l = 0;
        int r = m;

        while (l <= r) {

            // Number of elements taken from nums1
            // into the combined left partition.
            int p1 = l + (r - l) / 2;

            // Remaining elements needed from nums2
            // to complete the combined left partition.
            int p2 = half - p1;

            // Find the four elements surrounding the partitions.
            // Use infinity values when a partition is empty.

            int left1 = (p1 == 0)
                        ? Integer.MIN_VALUE
                        : nums1[p1 - 1];

            int right1 = (p1 == m)
                         ? Integer.MAX_VALUE
                         : nums1[p1];

            int left2 = (p2 == 0)
                        ? Integer.MIN_VALUE
                        : nums2[p2 - 1];

            int right2 = (p2 == n)
                         ? Integer.MAX_VALUE
                         : nums2[p2];

            // A partition is valid when every element in the
            // combined left portion is <= every element
            // in the combined right portion.

            if (left1 <= right2 && left2 <= right1) {

                // Valid partition found.

                if (total % 2 == 0) {

                    // Even length:
                    // Average of the two middle elements.
                    // Cast to long before addition to avoid overflow.

                    return ((long) Math.max(left1, left2)
                            + Math.min(right1, right2)) / 2.0;

                } else {

                    // Odd length:
                    // The left partition has one extra element.
                    // Its largest element is the median.

                    return Math.max(left1, left2);
                }

            } else if (left1 > right2) {

                // We took too many elements from nums1.
                // Move its partition towards the left.

                r = p1 - 1;

            } else {

                // We took too few elements from nums1.
                // Move its partition towards the right.

                l = p1 + 1;
            }
        }

        // Unreachable for valid problem inputs.
        return -1.0;
    }
}