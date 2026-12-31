class Solution {
    public int[][] generateMatrix(int n) {
        int[][] mat = new int[n][n];
        
        int top = 0, bottom = n - 1;
        int left = 0, right = n - 1;
        int ele = 1;
        
        while (top <= bottom && left <= right) {
            //Top row
            for (int j = left; j <= right; j++) {
                mat[top][j] = ele++;
            }
            top++;
            
            // Right column
            for (int i = top; i <= bottom; i++) {
                mat[i][right] = ele++;
            }
            right--;
            
            // Bottom row
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    mat[bottom][j] = ele++;
                }
                bottom--;
            }
            
            // 4. Bottom se Top (Left column)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    mat[i][left] = ele++;
                }
                left++;
            }
        }
        
        return mat;
    }
}