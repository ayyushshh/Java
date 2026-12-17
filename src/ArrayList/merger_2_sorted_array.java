package ArrayList;

import java.util.ArrayList;

public class merger_2_sorted_array {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8};
        int[] newArr = {1, 3, 5, 7, 9};
        ArrayList<Integer> arr2 = new ArrayList<>(arr.length + newArr.length);

        int x = 0;
        int y = 0;

        while (x < arr.length && y < newArr.length) {
            if (arr[x] < newArr[y]) {
                arr2.add(arr[x]);
                x++;
            } else {
                arr2.add(newArr[y]);
                y++;
            }
        }

        if (arr.length == x) {
            while (y < newArr.length) {
                arr2.add(newArr[y]);
                y++;
            }
        } else {
            while (x < arr.length) {
                arr2.add(arr[x]);
                x++;
            }
        }

        for (int i : arr2) {
            System.out.print(i + " ");
        }
    }
}