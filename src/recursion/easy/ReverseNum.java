package recursion.easy;

public class ReverseNum {
    public static void main(String[] args) {
        System.out.println(getRev(12345));

    }

    static int sum = 0;
    private static void getReverse(int num){
        if (num == 0) return;
        sum = (sum * 10) + (num % 10);
        getReverse(num / 10);
    }

    //  The another way to solve this question.
    private static int getRev(int num){

        int len = (int) Math.log10(num) + 1;
        return helper(num, len);
    }

    private static int helper(int num, int len) {

        if (num % 10 == num) return num;
        int rem = num % 10;

        return rem * (int) (Math.pow(10, len - 1))
                        + helper(num/10 , len - 1);
    }

}
