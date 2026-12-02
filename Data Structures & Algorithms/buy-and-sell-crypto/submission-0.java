class Solution {
    public int maxProfit(int[] prices) {
        int l = prices.length;
        int min = Integer.MAX_VALUE;
        int max = 0;

        for(int i=0;i<l;i++) {
            min = Math.min(min, prices[i]);
            int currProfit = prices[i] - min;
            max = Math.max(max, currProfit);
        }

        return max;

    }
}
