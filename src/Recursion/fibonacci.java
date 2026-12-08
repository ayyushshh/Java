package Recursion;

public class fibonacci {
    public static int  calculate(int n){
        if(n==0 || n==1){
            return n;
        }
        int sol = calculate(n-1) + calculate(n-2);
        return sol;
    }
    public static void main(String[] args) {
        System.out.println(calculate(25));
    }
}
