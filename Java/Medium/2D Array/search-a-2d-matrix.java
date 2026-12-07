//https://leetcode.com/problems/search-a-2d-matrix/
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int n = matrix.length;
        int top = 0;
        int bottom = n-1;
        int row = -1;

        while (top <= bottom){

            int mid = top + (bottom - top) / 2;

            if (target < matrix[mid][0]){
                
                bottom = mid - 1; 
            
            } else if ( target > matrix[mid][matrix[mid].length - 1]) {

                top = mid + 1;
            
            } else {
                
                row = mid; 
                break;
           
            }
        }

        if (row == -1 ) return false;


        int start = 0;
        int end = matrix[row].length-1;

        while (start <= end){

            int mid = start + (end - start)/2;

            if (target < matrix[row][mid]){
                
                end = mid - 1;
            
            } else if (target > matrix[row][mid]){

                start = mid + 1;

            } else {

                return true;

            }

        }
        return false;
    }
}

// 0ms
