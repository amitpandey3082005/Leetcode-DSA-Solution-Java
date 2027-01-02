class Solution {
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }

        int[] res = new int[2];

        int rightmostSetBit = xor & -xor;

        int num1 = 0;
        int num2 = 0;
        for (int num : nums) {
            if ((num & rightmostSetBit) != 0) {
                num1 ^= num;
            } else {
                num2 ^= num;
            }
        }
        res[0] = num1;res[1] = num2;
        return res;
    }
}
