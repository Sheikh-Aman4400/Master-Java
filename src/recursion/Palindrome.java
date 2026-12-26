package recursion;

public class Palindrome {
    public static void main(String[] args) {
        System.out.println(isPalindrome(1234321));
    }

    private static boolean isPalindrome(int num){
        return num == getRev(num);
    }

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
