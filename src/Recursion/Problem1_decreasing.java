package Recursion;
//first recursion problem
public class Problem1_decreasing {
    public static void decrease(int n){
        if(n==1){
            System.out.print(n);
            return;
        }
        System.out.print(n + " ");
        decrease(n-1);
    }
    public static void main(String[] args) {
        decrease(10);
    }
}
