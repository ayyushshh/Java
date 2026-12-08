package Sorting;

public class bubble_descending {
    public static void main(String[] args) {
        int[] arr = {27, 32, 32,11, 43, 532, 213, 423};
        for(int i =0; i< arr.length-1; i++){
            int swap =0;
            for(int j= arr.length-1; j>0; j--){
                if(arr[j] > arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swap++;
                }
            }
            if(swap==0) break;
        }
        for(int ar : arr){
            System.out.println(ar + " ");
        }
    }
}
