class Solution {
    public int[] productExceptSelf(int[] nums) {

        // at each index, we want product of left * product of right


        int[] res = new int[nums.length];
        int leftProd = 1;
        int rightProd = 1;

        res[0] = 1;
        for(int i = 1 ; i < nums.length; i++){
            leftProd = leftProd * nums[i-1];
            res[i] = leftProd;
        }
        
        for(int i = nums.length - 2 ; i >= 0; i--){
            rightProd *= nums[i+1];
            res[i] *= rightProd;
        }

        return res;
    }
}  
