class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
         // Always perform binary search on the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        // Number of elements required on the left side
        int half = (m + n + 1) / 2;

        while (low <= high) {

            // Partition positions
            int i = low + (high - low) / 2;
            int j = half - i;

            // Boundary values of both arrays
            int maxLeft1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int minRight1 = (i == m) ? Integer.MAX_VALUE : nums1[i];

            int maxLeft2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int minRight2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

            // Check whether the partition is valid
            if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {

                // Odd number of elements
                if ((m + n) % 2 == 1) {
                    return Math.max(maxLeft1, maxLeft2);
                }

                // Even number of elements
                return (Math.max(maxLeft1, maxLeft2)
                      + Math.min(minRight1, minRight2)) / 2.0;
            }

            // Move partition in the first array
            else if (maxLeft1 > minRight2) {
                high = i - 1;
            }

            else {
                low = i + 1;
            }
        }

        return 0.0;

    }
}
