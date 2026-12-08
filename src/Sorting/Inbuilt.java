package Sorting;
import java.util.Arrays;
//for reversing an array you have to import collections
import java.util.Collections;

public class Inbuilt {
    public static void main(String[] args) {
        Integer[] arr = {5,4,1,3,2};//this uses non-primitive(object-type) variable
//        this is for ascending order
        Arrays.sort(arr);
//        here you can give starting and ending index to which you want to sort
//        Arrays.sort(arr, 0, 3);
//        this is for descending order
//        Arrays.sort(arr, Collections.reverseOrder());
//        you can also do Arrays.sort(arr, starting-index, ending-index Collections.reverseOrder());
        //inbuilt sort
        for (int j : arr) {
            System.out.print(j + " ");
        }
    }
}
