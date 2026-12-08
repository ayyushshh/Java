package Arrays;

import java.util.*;

public class subarray {
    public static void subArr(int[] arr) {
        int ts = 0;
        int sum = 0;
        int smallestSum = Integer.MAX_VALUE;
        for (int i=0; i<arr.length; i++){
            for (int j=i ; j<arr.length; j++){
                sum = 0;
                for (int k=i; k<=j; k++){
                    sum += arr[k];
                    System.out.print(arr[k] + " ");
                }
                if(sum <= smallestSum){
                    smallestSum = sum;
                }
                ts++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total subarray are : " + ts);
        System.out.println("Smallest sum of subArray : " + smallestSum);
    }
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        subArr(arr);
    }
}
