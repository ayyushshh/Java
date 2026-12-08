package Recursion;

public class SortedArray {
    public static boolean check(int[] arr, int c){
        if(c == arr.length-1){
            return true;
        }
        if(arr[c] > arr[c+1]){
            return false;
        }
        return check(arr, c+1);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int count = 0;
        System.out.println(check(arr, count));
    }
}
