package recursion.patterns;

public class invertedTriangle {
    public static void main(String[] args) {

        print1(5);
        System.out.println();

        print2(5, 0);
        System.out.println();
    }



    private static void print1(int num){

        if (num == 0) return;
        int n = num;
        while (n > 0){
            System.out.print("*"+ " ");
            n--;
        }

        System.out.println();
        print1(num - 1);
    }

    private static void print2(int row, int col){

        if (row == 0) return;

        if (col < row){
            System.out.print("* ");
            print2(row , col + 1);
        } else {
            System.out.println();
            print2(row - 1, 0);
        }
    }
}
