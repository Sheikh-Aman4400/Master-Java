package sorting_algorithm;

import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int[] nums = {3, 6, 5, 7, 4, 8, 2, 1};
        nums = divide(nums);
        System.out.println(Arrays.toString(nums));
    }

    private static int[] divide (int[] arr){

        if (arr.length == 1) return arr;
        int mid = arr.length / 2;

        int[] leftHalf = divide(Arrays.copyOfRange(arr, 0, mid));
        int[] rightHalf = divide(Arrays.copyOfRange(arr, mid, arr.length));

        return merge(leftHalf , rightHalf);
    }

    private static int[] merge (int[] firstHalf, int[] secondHalf){
        int[] merged = new int[firstHalf.length + secondHalf.length];

        int i = 0,
            j = 0,
            k = 0;

        while (i < firstHalf.length && j < secondHalf.length){

            if (firstHalf[i] < secondHalf[j]){
                merged[k] = firstHalf[i];
                i++;
            } else {
                merged[k] = secondHalf[j];
                j++;
            }

            k++;
        }

        while (i < firstHalf.length){
            merged[k] = firstHalf[i];
            i++;
            k++;
        }

        while (j < secondHalf.length){
            merged[k] = secondHalf[j];
            j++;
            k++;
        }

        return merged;
    }
}
