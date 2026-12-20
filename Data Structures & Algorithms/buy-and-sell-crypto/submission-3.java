class Solution {
    public int maxProfit(int[] prices) {

        //if prices keep on rising we want to wait
        // but at a point it may drop
        // when it drops than current, we should consider that as purchase time

        //meaning:
        // if next is smaller, move left
        // if next is larget, move right while holding left, and comapare max

        // any time price becomes smaller than left, we can move left to that day
        // and start checking again

        // no bonus for holding longer time, its just the extremes comparision

        int n = prices.length;
        if(n <= 1){
            return 0;
        }

        int left = 0;
        int right = 1;
        int maxP = 0;

        while(right < n){

            int profit = prices[right] - prices[left];
            if(profit > 0){
                right++;
                maxP = Math.max(maxP, profit);
            } else {
                left = right;
                right ++;
            }

        }

        return maxP;
        
    }
}
