package recursion.easy;

public class FindArray {
    public static void main(String[] args) {
        int[] nums = {5, 4, 3, 1};
        System.out.println(isSorted(nums));
    }

    private static boolean isSorted(int[] arr){
        boolean findAsc = arr[0] <= arr[1];
        return helper(arr, 0, findAsc);
    }

    private static boolean helper(int[] arr, int index, boolean isAsc){

        if (index == arr.length - 1){
            return true;
        } else if (arr[index] > arr[index + 1] && isAsc){
            return false;
        } else if (arr[index] < arr[index + 1] && !isAsc){
            return false;
        }

        return helper(arr, ++index, isAsc);
    }
}
