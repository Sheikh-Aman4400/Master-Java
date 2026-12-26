package recursion;

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int[] nums = {5, 4, 3, 7, 1};
        sort(nums, 0, nums.length - 1);
        System.out.println(Arrays.toString(nums));
    }

    private static void sort(int[] arr, int lo, int hi){
        if (lo >= hi) return;

        int start = lo;
        int end = hi;

        int mid = start + (end - start) / 2;
        int pivot = arr[mid];

        while (start <= end){

            while (arr[start] < pivot){
                start++;
            }

            while (arr[end] > pivot){
                end--;
            }

            if (start <= end){
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;

                start++;
                end--;
            }
        }

        // Now pivot at its right place , Recursion take place.
        sort(arr, lo, end);
        sort(arr, start, hi);
    }
}
