package Arrays;
//here time complexity will be o(n)
public class kadanes_Algorithm {
    public static void kadane(int[] arr){
        int cs = 0;
        int ms = Integer.MIN_VALUE;
        for (int i=0; i< arr.length; i++){
            cs = arr[i] + cs;
            if(cs < 0){
                cs =0;
            }
            ms = Math.max(cs,ms);
        }
        System.out.println(ms);
    }
    public static void main(String[] args) {
        int[] arr = {-2, -3, 4, -1, -2, 1, 5, -3};
        kadane(arr);
    }
}
