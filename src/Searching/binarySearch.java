package Searching;
// binary search time complexity is O(log n)
public class binarySearch {
    public static int BinarySearch(int[] arr, int num) {
        int startingIndex = 0;
        int endingIndex = arr.length -1;

        while(startingIndex <= endingIndex){
            int middle = (startingIndex + endingIndex) / 2;

            if(arr[middle] == num){
                return middle;
            }
            if(arr[middle] < num){
                startingIndex = middle + 1;
            }else {
                endingIndex = middle -1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {2,3,5,6,7,8,9,14,45,50,60};
        int num = 14;

        int value = BinarySearch(arr, num);
        System.out.println(value);
    }
}
