class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int targetRow = -1;
        int n = matrix[0].length - 1;

        int low = 0;
        int high = matrix.length - 1;
        int mid;

        // Binary search to identify the target row
        while (low <= high) {

            mid = low + (high - low) / 2;

            if (target >= matrix[mid][0]) {
                targetRow = mid;
                low = mid + 1;
                System.out.println("target = " + target);
                System.out.println("mid = " + mid);
                System.out.println("targetRow = " + targetRow);
            }
            else {
                high = mid - 1;
            }
        }
        

        // Target is smaller than the first element
        if (targetRow == -1) return false;
        System.out.println("targetRow : " + targetRow);
        // Binary search within the identified row
        low = 0;
        high = n;

        while (low <= high) {

            mid = low + (high - low) / 2;

            if (matrix[targetRow][mid] == target)
                return true;

            if (matrix[targetRow][mid] < target)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return false;
    }
}