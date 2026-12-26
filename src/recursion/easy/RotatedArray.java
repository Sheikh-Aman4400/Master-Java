package recursion.easy;

public class RotatedArray {
    public static void main(String[] args) {
        int[] num = {7, 8, 9, 20, 1, 2, 3, 4, 5};
        System.out.println(binarySearch(num, 6, 0, num.length - 1));
    }

    private static int binarySearch(int[] arr, int target, int start, int end){

        if (start > end) return -1;
        int mid = start + (end - start) / 2;
        if (arr[mid] == target) return mid;

        if (arr[start] <= arr[mid]){

            if (target >= arr[start] && arr[mid] >= target){
                return binarySearch(arr, target, start, --mid);
            } else {
                return binarySearch(arr, target, ++mid, end);
            }

        }

        if (target >= arr[mid] && arr[end] >= target){
            return binarySearch(arr, target, ++mid, end);
        }

        return binarySearch(arr, target, start, --mid);
    }
}
