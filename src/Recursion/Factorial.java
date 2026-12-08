package Recursion;

public class Factorial {
    public static int calFactorial(int n){
        if(n == 0) {
            return 1;
        }
        int fn = n * calFactorial(n-1);
        return fn;
    }
    public static void main(String[] args) {
        System.out.println(calFactorial(5));
    }
}
