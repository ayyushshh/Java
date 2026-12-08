package Questions;

import java.util.Scanner;

public class decimalToBinary {
    public static void convert(int num){
        int myNum = num;
        int pow = 0;
        int remainder = 0;
        int bigNum = 0;
        while (myNum > 0){
            remainder = myNum % 2;
            bigNum += remainder * (int)Math.pow(10, pow);
            pow++;
            myNum /= 2;
        }
        System.out.println(bigNum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        convert(num);
    }
}
