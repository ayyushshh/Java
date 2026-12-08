// using prefix sum
package Arrays;

public class maximumSubArraySum_II {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, -1, -3};
        int[] prefix = new int[arr.length];


        // Step 1: Build prefix sum array
        for (int i=0; i<arr.length; i++){
//            this is the another way to get prefix sum
//            prefix[i] = maxSum + arr[i];
//            maxSum = prefix[i];
//            basically we use this formula to calculate prefix array
            prefix[i] = (i == 0) ? arr[i] : prefix[i-1] + arr[i];
        }
        int maxSum = Integer.MIN_VALUE;
        // Step 2: Try all subarrays using prefix sums

        for (int i=0; i< arr.length; i++){
            int startingIndex = i;
            for (int j=i; j< arr.length; j++){
                int endingIndex = j;
                int currentSum = (i == 0) ? prefix[endingIndex] : prefix[endingIndex] - prefix[startingIndex - 1];

                if(currentSum > maxSum){
                    maxSum = currentSum;
                }
            }
        }
        System.out.println(maxSum);
    }
}