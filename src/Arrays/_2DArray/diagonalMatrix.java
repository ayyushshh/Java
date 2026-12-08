package Arrays._2DArray;

public class diagonalMatrix {
    public static void diagonal(int[][] arr){
        int sum = 0;
//        for (int i=0; i<arr.length; i++){ //(here tc is O(n^2)) --> it is just a brute force technique
//            for(int j=0; j<arr[0].length; j++){
//                if(i == j){
//                    sum += arr[i][j];
//                }else if( i+j == arr.length-1){
//                    sum += arr[i][j];
//                }
//            }
//        }
        for(int i=0; i<arr.length; i++){
            sum += arr[i][i];
            if(i != (arr[i].length-1-i)) {
                sum += arr[i][arr.length - 1 - i];
            }
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3}, {5, 6, 7}, {9, 10, 11}};
        diagonal(arr);
    }
}
