package Arrays._2DArray.problem;

import java.util.Arrays;

public class Transpose {
    public static void transpose(int[][] matrix){
        int row = matrix.length;
        int col = matrix[0].length;

        int[][] newMatrix = new int[col][row];
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                newMatrix[j][i] = matrix[i][j];
            }
        }
        System.out.println(Arrays.deepToString(newMatrix));
    }
    public static void main(String[] args) {
        int [][] arr = {{1,2,3}, {4,5,6}, {7,8,9}};
        transpose(arr);
    }
}
