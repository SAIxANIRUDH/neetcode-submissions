class Solution {
    public int maxProfit(int[] prices) {
        int maxDiff = 0;
        int diff = 0;
        for(int i =0;i<prices.length;i++){
            for(int j = i+1;j<prices.length;j++){
                diff = prices[j] - prices [i];
                maxDiff = Math.max(diff,maxDiff);
            }
        }
        return maxDiff;
    }
}
