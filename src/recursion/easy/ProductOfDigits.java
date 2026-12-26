package recursion.easy;

public class ProductOfDigits {
    static void main(String[] args) {
        System.out.println(product(12345));
    }

    static int product(int num){
        if (num % 10 == num) return num;
        return (num % 10) * product(num / 10);
    }
}
