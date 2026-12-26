package recursion.easy;

public class SumOfN {
    public static void main(String[] args) {
        System.out.println(sumN(5));
    }

    private static int sumN(int num){
        if (num <= 1)   return 1;
        return num + sumN(num - 1);
    }
}
