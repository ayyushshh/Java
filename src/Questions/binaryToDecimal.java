package Questions;
//binary to decimal

import java.util.Scanner;

public class binaryToDecimal {
    public static void convert(int num){
        int myNum = num;
        int power = 0;
        int decimal = 0;
        for (int i=0; myNum>0 ; i++){
            int lastDigit = myNum % 10;
            decimal += lastDigit * (int)Math.pow(2, power);
            power++;
            myNum /= 10;
        }
        System.out.println(decimal);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        convert(num);
    }
}
