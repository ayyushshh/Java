package Recursion;

public class Last_occurrence {
    public static int index(int[] arr, int i, int k){
        if(i == 0){
            return -1;
        }
        if(arr[i] == k){
            return i;
        }
        return index(arr, i-1, k);
    }
    //second approach
    //first look forward then compare with itself
    public static int i(int[] arr, int i, int k){
        if(i == arr.length-1){
            return -1;
        }
        int isFound = i(arr, i+1, k);
        if(isFound == -1 && arr[i] == k){
            return i;
        }
        return isFound;
    }
    public static void main(String[] args) {
        int[] arr = {2,4,6,2,8,9,5,3,5};
        System.out.println(index(arr, arr.length-1,5));
    }
}
