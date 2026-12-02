class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int left = 0;
        int right = matrix.length * matrix[0].length - 1;

        while(left <= right) {
            int mid = (left + right) / 2;
            int midR = mid / matrix[0].length;
            int midC = mid % matrix[0].length;

            if(matrix[midR][midC] < target) {
                left = mid + 1;
            }
            else if(matrix[midR][midC] > target) {
                right = mid - 1;
            }
            else {
                return true;
            }
        }

        return false;
    }
}
