package Arrays._2DArray;
import java.util.Arrays;
import java.util.Scanner;

public class initialization {
    public static void main(String[] args){
        int[][] matrix = new int[3][4];
        Scanner sc = new Scanner(System.in);
        int n = matrix.length;
        int m = matrix[0].length;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
/*
        for (int[] ints : matrix) {
            for (int j = 0; j < m; j++) {
                System.out.print(ints[j] + " ");
            }
            System.out.println();
        }
*/      //one more way to print a 2d array
        System.out.println(Arrays.deepToString(matrix));
    }
}
