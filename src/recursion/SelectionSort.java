package recursion;

import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] nums = {2, 1, 4, 6, 5, 8, 3};
        sort(nums, nums.length - 1, 0, 0);
        System.out.println(Arrays.toString(nums));
    }

    private static void sort(int[] arr, int row, int col, int maxIndex){


        if (row == 0) return;

        if (col <= row) {
            if (arr[col] > arr[maxIndex]) {
                maxIndex = col;
            }
            sort(arr, row, col + 1, maxIndex);
        } else {
            int temp = arr[maxIndex];
            arr[maxIndex] = arr[row];
            arr[row] = temp;

            sort(arr, row - 1, 0, 0);
        }
    }
}
