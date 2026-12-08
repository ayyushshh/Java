package Sorting;

public class bubbleSort {
    public static void BubbleSort(int[] arr){
        for (int i=0;i<arr.length-1; i++){
            int swap = 0;
            for (int j=0; j<arr.length-1-i; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap++;
                }
            }
            if(swap == 0){
                return;
            }
        }
    }
    public static void printArr(int[] arr){
        for (int i=0; i< arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {27, 32, 32,11, 43, 532, 213, 423};
        BubbleSort(arr);
        printArr(arr);
    }
}
