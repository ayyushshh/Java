package Arrays;

public class wave_array {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int start = 0;
        int end = start+1;
        while (start < arr.length){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start += 2;
            end += 2;
        }
        for (int i: arr){
            System.out.print(i + " ");
        }
    }
}
