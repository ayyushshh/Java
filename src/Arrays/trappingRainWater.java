package Arrays;

public class trappingRainWater {
    public static int find(int[] height){
        //created two auxiliary array
        if(height.length <= 2){
            return 0;
        }
        int[] firstArr= new int[height.length];
        int[] secondArr = new int[height.length];

//this is for finding auxiliary array
        firstArr[0] = height[0];
        for(int i=1; i<height.length; i++){
            firstArr[i] = Math.max(height[i], firstArr[i - 1]);
        }
        secondArr[height.length - 1] = height[height.length - 1];
        for(int i=height.length - 2; i>=0; i--){
            secondArr[i] = Math.max(height[i], secondArr[i + 1]);
        }
        int trappedWater = 0;
        for(int i=0; i<height.length; i++){
            int waterLevel = Math.min(firstArr[i], secondArr[i]);
            trappedWater += waterLevel- height[i];
        }
        return trappedWater;
    }
    public static void main(String[] args) {
        int[] height = {4,2,0,6,3,2,5};
        int ans = find(height);
        System.out.println(ans);
    }
}


