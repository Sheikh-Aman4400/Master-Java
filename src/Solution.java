import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

class Solution {
    static void main(String[] args) {
        int[][] nums = {
                {1,2,3},
                {4,5,6},{7,8,9}};
        rotate(nums);
    }
    public static void rotate(int[][] matrix) {

        for (int row = 0; row < matrix.length; row++){
            swap(matrix[row], 0, matrix[row].length - 1);
        }

        for (int row = 0; row < matrix.length; row++) {

            for (int col = row + 1; col < matrix.length; col++) {

                int temp = matrix[row][col];

                matrix[row][col] = matrix[col][row];

                matrix[col][row] = temp;
            }
        }
    }

    private static void swap(int[] row, int start, int end){

        while (start < end){

            int temp = row[start];
            row[start] = row[end];
            row[end] = temp;

            start++;
            end--;
        }
    }


}