package Arrays;

public class rotate_Array {
    //this is simple reversing
    public static int[] R(int start, int end, int[] nums){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
        return nums;
    }
    //a very worst approach creating a new arr and inserting in it
    public static void R2(int[] arr, int target){
        int[] newArr = new int[arr.length];
        int start = target;
        for(int i=0; i<arr.length; i++){
            if(start == arr.length-1){
                start = 0;
            }
            newArr[i] = arr[start];
            start++;
        }
        for(int i: newArr){
            System.out.println(i + " ");
        }
    }
    public static void main(String[] args) {
        //ex - {12, 31, 41, 142, 234} rotate it by 2 means from start or end
        // let say it says end {142, 234, 12, 31, 41}
        // form right {41, 142, 234, 12, 31}
        // worst approach
        int[] arr = {12, 31, 41, 142, 234};
        int target = 15;
        target %= arr.length;
        R2(arr, target);
        //here what we does is reverse the target part first in the original arr
        R(0, target-1, arr);
        //next we reverse the except target value
        R(target, arr.length-1, arr);
        //and lastly we reverse the whole arr
        R(0, arr.length-1, arr);
        for(int i: arr){
            System.out.print(i + " ");
        }
    }
}
