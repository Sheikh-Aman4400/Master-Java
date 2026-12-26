package recursion;

import java.util.Arrays;

public class MergeSort2 {
    public static void main(String[] args) {
        int[] nums = {3, 6, 5, 7, 4, 8, 2, 1};
        divide(nums, 0, nums.length);
        System.out.println(Arrays.toString(nums));
    }

    // In this method we change array directly without copy reference.
    private static void divide (int[] arr, int start, int end){

        if ((end - start) == 1) return;
        int mid = start + (end - start) / 2;

        divide(arr, start, mid);
        divide(arr, mid, end);
        merge(arr, start, end, mid);
    }

    private static void merge(int[] arr, int start, int end, int mid) {

        int[] merged = new int[end - start];

        int i = start;
        int j = mid;
        int k = 0;

        while (i < mid && j < end) {

            if (arr[i] <= arr[j]) {
                merged[k++] = arr[i++];
            } else {
                merged[k++] = arr[j++];
            }
        }

        while (i < mid) {
            merged[k++] = arr[i++];
        }

        while (j < end) {
            merged[k++] = arr[j++];
        }

        System.arraycopy(merged, 0, arr, start, merged.length);
    }
}
