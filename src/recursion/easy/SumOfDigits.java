package recursion.easy;

public class SumOfDigits {
    static void main(String[] args) {
        System.out.println(sumDigit(12345));
    }

    private static int sumDigit(int num){
        if (num <= 0) return 0;
        return num % 10 + sumDigit(num / 10);
    }
}
