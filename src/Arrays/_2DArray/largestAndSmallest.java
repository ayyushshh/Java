package Arrays._2DArray;
import java.util.Scanner;

public class largestAndSmallest {
    public static void find(int[][] arr, int key){
        int largest = 0;
        int smallest = 0;
        int n = arr.length;
        int m = arr[0].length;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(arr[i][j] > largest){
                    largest = arr[i][j];
                }
            }
            for(int j=0; j<m; j++){
                if(arr[i][j] < smallest){
                    smallest = arr[i][j];
                }
            }
        }

        System.out.println("The largest number is " + largest);
        System.out.println("The smallest number is " + smallest);

        for (int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                if(arr[i][j] == key){
                    System.out.println("key found at :" + i + "," + j);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        int n = arr.length;
        int m = arr[0].length;
        for (int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int key = sc.nextInt();
        find(arr, key);
    }
}
