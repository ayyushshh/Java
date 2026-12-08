package Recursion;

public class Calculatepown {
    public static int power(int x, int n){
        if(n==0){
            return 1;
        }
        return x*power(x, n-1);
    }
    public static int optimized(int x, int n){
        //currently its tc is O(log n)
        if(n==0){
            return 1;
        }
        int val = optimized(x, n/2) ;
        int ne = val * val;
        if(n%2 !=0){
            ne *=x;
        }
        return ne;
    }
    public static void main(String[] args) {
        System.out.println(optimized(2, 10));
    }
}
