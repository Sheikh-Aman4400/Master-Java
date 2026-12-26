package recursion.easy;

import java.util.ArrayList;

public class FindOccurrenceList {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 3, 4, 5, 3, 6, 3, 7, 8, 3};

        System.out.println(getOccurrence(nums, 3,0));

    }


    private static ArrayList<Integer> getOccurrence(int[] arr, int target, int index){
        ArrayList<Integer> result = new ArrayList<>();

        if (index == arr.length) return result;
        if (arr[index] == target)   result.add(index);

        ArrayList<Integer> ansFromEveryFunCall =  getOccurrence(arr, target, ++index);
        result.addAll( ansFromEveryFunCall);
        return result;
    }
}
