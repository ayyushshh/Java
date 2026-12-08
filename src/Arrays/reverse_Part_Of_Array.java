package Arrays;

public class reverse_Part_Of_Array {
    public static void main(String[] args) {
        int[] arr = {12, 4, 13, 421, 31, 34, 14};
        int s = 2;
        int e = 5;
        while (s < e){
            int temp = arr[s];
            arr[s] = arr[e];
            arr[e] = temp;
            s++;
            e--;
        }
        for (int i : arr){
            System.out.print(i+" ");
        }
    }
}
