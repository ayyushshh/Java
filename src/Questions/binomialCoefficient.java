package Questions;

import java.util.Scanner;

public class binomialCoefficient {
    public static int factorial(int num){
        int temp = 1;
        for (int i=1; i<=num ; i++){
            temp = temp*i;
        }
        return temp;
    }
    public static int calculate(int n, int r){
        int nCr = factorial(n) / (factorial(r) * factorial(n - r));
        return nCr;
    }
    public static void main(String[] args) {
        //formula of binomial coefficient ->nCr = n!/r!*(n-r)!
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int result = calculate(n, r);
        System.out.println(result);
    }
}
