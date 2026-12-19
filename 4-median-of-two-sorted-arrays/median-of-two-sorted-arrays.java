class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Hamesha chhote array par binary search lagayein taaki TLE na aaye
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int left = 0, right = m;

        while (left <= right) {
            // nums1 ka partition point (mid)
            int mid1 = left + (right - left) / 2;
            // bache hue elements nums2 se lenge taaki left half barabar rahe
            int mid2 = (m + n + 1) / 2 - mid1;

            // Left aur Right boundaries ke elements
            int l1 = (mid1 == 0) ? Integer.MIN_VALUE : nums1[mid1 - 1];
            int l2 = (mid2 == 0) ? Integer.MIN_VALUE : nums2[mid2 - 1];

            int r1 = (mid1 == m) ? Integer.MAX_VALUE : nums1[mid1];
            int r2 = (mid2 == n) ? Integer.MAX_VALUE : nums2[mid2];

          
            if (l1 <= r2 && l2 <= r1) {
                if ((m + n) % 2 == 0) {
                    return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
                } else {
                    return Math.max(l1, l2);
                }
            }  
            else if (l1 > r2) {
                right = mid1 - 1;
            } 
            else {
                left = mid1 + 1;
            }
        }
        return 0.0;
    }
}
