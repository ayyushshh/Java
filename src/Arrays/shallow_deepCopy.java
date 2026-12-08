package Arrays;
import java.util.Arrays;

public class shallow_deepCopy {
    public static void main(String[] args) {
        //shallow copy example
        int arr[] = {23, 32, 43, 34, 4};
        int x[] = arr;
        // x[0] = 100;
        //example of deep copy
        int[] newArr = Arrays.copyOf(arr, arr.length);
        newArr[0] = 100;
        System.out.println(arr[0] + " " + x[0] + " " + newArr[0]);
    }
}
