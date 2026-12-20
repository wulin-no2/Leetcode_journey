class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        // turn into a 1D array
        int n = matrix.length;
        int m = matrix[0].length;
        // search matrix[][0] first to decide which row
        int left = 0;
        int right = n - 1;
        int row = -1;
        while(left <= right){
            int mid = (left + right) / 2;
            if(matrix[mid][0] == target) return true;
            if(matrix[mid][0] > target) right = mid - 1;
            else {
                row = mid;
                left = mid + 1;
            }
        }
        if (row == -1) return false;
        // find column
        left = 0;
        right = m - 1;
        while(left <= right){
            int mid = (left + right) / 2;
            if(matrix[row][mid] == target) return true;
            if(matrix[row][mid] > target) right = mid - 1;
            else {
                left = mid + 1;
            }
        }
        return false;


    }
}