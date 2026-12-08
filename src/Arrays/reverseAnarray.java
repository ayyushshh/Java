package Arrays;
//this will more safe approach to reverse an array
//here tc is O(n) and sc is O(1)
//this is a two pointer question
public class reverseAnarray {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5};
        int start = 0;
        int lastIndex = arr.length - 1;

        while (start < lastIndex) {
            int temp = arr[start];
            arr[start] = arr[lastIndex];
            arr[lastIndex] = temp;
            start++;
            lastIndex--;
        }
        for (int val : arr) {
            System.out.print(val + " ");
        }
    }
}



//this is the code where we create a new array
//so here time complexity will be O(n)
//and its space complexity will be O(n) bsc of new array
//public class reverseAnarray {
//    public static void reverseArray(int[] arr, int[] newArr){
//        int num = 0;
//        int oldArr = arr.length - 1;
//        for(int i=0; i< arr.length; i++){
//            newArr[num] = arr[oldArr];
//            num++;
//            oldArr--;
//        }
//    }
//    public static void main(String[] args){
//        int[] arr = {1,2,3,4,5,6,7,8,9};
//        int[] newArr = new int[arr.length];
//        reverseArray(arr, newArr);
//
//        for (int val : newArr) {
//            System.out.print(val + " ");
//        }
//    }
//}
