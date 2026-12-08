package Arrays;

public class secondMax_IN_Array {
    public static void main(String[] args) {
        // this is for two loops
        int[] arr = {12, 412, 2, 42, 55, 123, 46, 68};
        int max = Integer.MIN_VALUE;
        int sMax = Integer.MIN_VALUE;
        for (int j : arr) {
            if (j > max) max = j;
        }
        for (int x : arr) {
            if (x > sMax && x != max) sMax = x;
        }
        System.out.println(sMax);
        // this is with single loop

    }
}
