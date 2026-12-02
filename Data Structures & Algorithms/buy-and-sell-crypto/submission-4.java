class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;

        int left =0; 
        int right = left+1;
        int sum = 0;
        int maxp = 0;

        while (right < n) {

            if (prices[left] < prices[right]) {
                sum = prices[right] - prices[left];
                maxp = Math.max(maxp, sum);
            } else {
                left = right;
            }

            right++;
        }

        return maxp;
        
    }
}
