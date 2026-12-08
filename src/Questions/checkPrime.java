package Questions;

import java.util.Scanner;

public class checkPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int checkNum = sc.nextInt();

        if (checkNum <= 1) {
            System.out.println("number is not prime");
            return;
        }

        for (int i = 2; i <= Math.sqrt(checkNum); i++) {
            if (checkNum % i == 0) {
                System.out.println("number is not prime");
                return;
            }
        }

        System.out.println("number is prime");
    }
}