package Recursion;
// tc and sc = O(n)
public class First_occurrence {
    public static int index(int[] arr, int i, int k){
        if(arr.length-1 == i){
            return -1;
        }
        if(arr[i] == k){
            return i;
        }
        return index(arr, i+1, k);
    }
    public static void main(String[] args) {
        int[] arr = {2,4,6,2,8,9,5,3,7};
        System.out.println(index(arr,0,5));
    }
}
