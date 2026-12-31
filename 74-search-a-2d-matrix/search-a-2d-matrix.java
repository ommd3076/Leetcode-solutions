class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0] == null || matrix[0].length == 0) {
            return false;
        }
        int m = matrix.length, n = matrix[0].length;
        long left = 0, right = (long) m * n - 1;
        
        while (left <= right) {
            long mid = left + (right - left) / 2;
            int midVal = matrix[(int) (mid / n)][(int) (mid % n)];
            if (midVal == target) return true;
            else if (midVal < target) left = mid + 1;
            else right = mid - 1;
        }
        return false;
    }
}