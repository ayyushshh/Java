package Arrays;

public class Best_time_buy_and_sell_stocks {
    public static int Solution(int[] prices){

        //its tc will O(n)
        int buyPrice = Integer.MAX_VALUE;
        // int sellDateProfit = 0;
        int maxProfit = 0;
        for(int i=0; i<prices.length; i++){
            if(buyPrice < prices[i]){
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(profit, maxProfit);
            }else{
                buyPrice = prices[i];
            }
        }

        //here its tc is O(n^2) bsc of two loop
        // for(int i=0; i<prices.length; i++){
        //     buyPrice = prices[i];
        //     for(int j=i+1; j<prices.length; j++){
        //         sellDateProfit = prices[j] - buyPrice ;
        //         maxProfit = Math.max(maxProfit, sellDateProfit);
        //     }
        // }
            return maxProfit;
        }

    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        int sol = Solution(prices);
        System.out.println(sol);
    }
}
