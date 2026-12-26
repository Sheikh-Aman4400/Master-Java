package recursion.easy;

import java.util.ArrayList;
import java.util.List;

public class FindOccurrence {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 3, 4, 5, 3, 6, 3, 7, 8, 3};
        getOccurrence(nums, 3,0);
        System.out.println(result);
    }

    private static List<Integer> result = new ArrayList<>();
    private static void getOccurrence(int[] arr, int target, int index){

        if (index == arr.length) return;
        if (arr[index] == target)   result.add(index);

        getOccurrence(arr, target, ++index);
    }
}
