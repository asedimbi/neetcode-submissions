class Solution {
    public int trap(int[] heights) {
        

        //at every index, we need to know
        //what is the left max heiht
        //what is the right max height
        //we choose the min of these and subtract the height at the index

        //we can make an array of left max heights
        //we can make an array of right max heights

        int n = heights.length;
        int[] leftHeights = new int[n];
        int[] rightHeights = new int[n];

        for(int i = 1; i < n; i++){
            leftHeights[i] = Math.max(leftHeights[i - 1], heights[i-1]);
        }

        for(int i = n - 2; i > 0; i--){
            rightHeights[i] = Math.max(rightHeights[i + 1], heights[i+1]);
        }


        int waterTrapped = 0;

        for(int i = 0; i < n; i++){

            int sum = Math.min(leftHeights[i], rightHeights[i]) - heights[i];

            if(sum > 0){
                waterTrapped += sum;
            }

        }

        return waterTrapped;

    }
}
