import java.util.*;
//here time complexity will be O(n)

public class largestNumber {
    public static int func(int[] num){
        int largest = Integer.MIN_VALUE;
//        int smallest = Integer.MAX_VALUE;
        for( int i=1; i<num.length ; i++){
            if(largest <= num[i]){
                largest = num[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int[] num = { 89, 92, 45, 56, 99, 100};
//        int temp = num[0];

        System.out.println("the largest number in this array is : " +  func(num));
    }
}
