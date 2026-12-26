package recursion.easy;

public class FindTarget {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,6,77, 55, 66};
        System.out.println(getTargetIndex(nums, 77, 0));
        System.out.println(getTarget(nums, 77, 0));
    }

    private static boolean getTarget(int[] arr, int target, int index){

        if (index == arr.length) return false;
        return arr[index] == target || getTarget(arr, target, ++index);
    }

    // To get the index
    private static int getTargetIndex(int[] arr, int target, int index){

        if (index == arr.length)    return -1;
        if (arr[index] == target)   return index;

        return getTargetIndex(arr, target, ++index);
    }
}
