class Solution {
    public int[] productExceptSelf(int[] nums) {

        // at each index, we want product of left * product of right

        int[] leftProd = new int[nums.length];
        int[] rightProd = new int[nums.length];
        Arrays.fill(leftProd, 1);
        Arrays.fill(rightProd, 1);

        for(int i = 1 ; i < nums.length; i++){
            leftProd[i] = leftProd[i-1] * nums[i-1];
        }
        
        for(int i = nums.length - 2 ; i >= 0; i--){
            rightProd[i] = rightProd[i+1] * nums[i+1];
        }

        int res[] = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            res[i] = leftProd[i] * rightProd[i];
        }

        return res;
    }
}  
