package Arrays;

import java.util.Scanner;
import java.util.Arrays;

public class basic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[100];
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();

        System.out.println("maths: " + marks[0] + " Physics: " + marks[1] + " Chemistry: " + marks[2]);

        marks[2] = 100;
        System.out.println("Chemistry: " + marks[2]);

        System.out.println(marks.length);
        //one more way to print an array
        System.out.println(Arrays.toString(marks));
    }
}
