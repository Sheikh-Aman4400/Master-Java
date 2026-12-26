package recursion.easy;

public class CountNum {
    public static void main(String[] args) {
        System.out.println(getZero(30000100));
    }

    private static int getZero(int num){
        return helper(num, 0);
    }

    private static int helper(int num, int count){
       if (num == 0) return count;

       int rem = num % 10;
       if (rem == 0) return helper(num / 10, ++count);
       return helper(num / 10, count);
    }
}
