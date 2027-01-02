class Solution {
    public int singleNumber(int[] arr) {
         if (arr == null || arr.length == 0) {
            return 0; 
        }
        int unique = 0;

        for(int ele:arr){
            unique^=ele;
        }
        return unique;
    }
}