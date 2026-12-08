package Questions;

import java.util.Scanner;

public class primeInRange {

    public static void printPrimes(int range) {
        for (int num = 2; num <= range; num++) {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(num + " ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the upper limit to find prime numbers:");
        int range = sc.nextInt();
        printPrimes(range);
    }
}