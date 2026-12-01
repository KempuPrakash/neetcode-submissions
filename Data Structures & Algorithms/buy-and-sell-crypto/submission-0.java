class Solution {
    public int maxProfit(int[] prices) {
        int max=0;
        int lowest=prices[0];
        for(int i=1;i<prices.length;i++)
        {
            int res=prices[i]-lowest;
            max=Math.max(max,res);
            lowest=Math.min(lowest,prices[i]);
        }
        return max;
        
    }
}
