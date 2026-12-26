package recursion.easy;

public class FunctionCall {
    static void main(String[] args) {

        fun(5);

        System.out.println();

        funRev(5);

    }

    private static void funRev(int num){

        if (num < 1){
            return;
        }

        System.out.print(num + " ");
        funRev(num - 1);
    }

    private static void fun(int num){

        if (num < 1){
            return;
        }

        fun(num - 1);
        System.out.print(num + " ");

    }
}
