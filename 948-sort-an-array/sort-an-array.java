class Solution {
    public static void merge(int[] nums, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] a = new int[n1];
        int[] b = new int[n2];

        for (int i = 0; i < a.length; i++) {
            a[i] = nums[left + i];
        }

        for (int i = 0; i < b.length; i++) {
            b[i] = nums[mid + 1 + i];
        }

        int i = 0, j = 0, k = left;

        while (i < a.length && j < b.length) {
            if (a[i] > b[j]) {
                nums[k++] = b[j++];
            } else {
                nums[k++] = a[i++];
            }
        }

        while (i < a.length) nums[k++] = a[i++];
        while (j < b.length) nums[k++] = b[j++];
    }

    public static void merge(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2; // to prevent overflow 
        merge(nums, left, mid);
        merge(nums, mid + 1, right);
        merge(nums, left, mid, right);
    }

    public int[] sortArray(int[] nums) {
        if (nums == null || nums.length <= 1) return nums;
        merge(nums, 0, nums.length - 1);
        return nums;
    }
}
