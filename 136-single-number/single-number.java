class Solution {
    public int singleNumber(int[] arr) {
         if (arr == null || arr.length == 0) {
            return 0; 
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num < min) min = num;
            if (num > max) max = num;
        }

        int[] freq = new int[max - min + 1];

        for (int num : arr) {
            freq[num - min]++;
        }

        for (int num : arr) {
            if (freq[num - min] == 1) {
                return num;
            }
        }

        return 0; 
    }
}