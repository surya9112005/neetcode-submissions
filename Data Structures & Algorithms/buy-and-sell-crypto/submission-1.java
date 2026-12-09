class Solution {
    public int maxProfit(int[] prices) {
        int buy=Integer.MAX_VALUE;
        int profit=0;
        for(int i=0;i<prices.length;i++){
            int price=prices[i];
            if(buy>price){
                buy=price;
            }
            else{
                if(price-buy>profit){
                    profit=price-buy;
                }
            }
        }
        return profit;

        
    }
}
