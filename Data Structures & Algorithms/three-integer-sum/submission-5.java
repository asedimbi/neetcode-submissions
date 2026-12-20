class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        //we can choose a, b, and then look for -(a+b)
        //how to avoid a duplicate?

        //can we make a set of each, and compare set against set?

        // oh. array can be sorted initially thought abt this
        // no need to return indices

        //sorting gives the order also

        //similar to prev, if sum is exceeding we can reduce from right
        // or increase from left if reducing

        Arrays.sort(nums);

        List<List<Integer>> triplets = new ArrayList<>();

        for(int i = 0; i < nums.length - 2 ; i++){

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int target = 0 - nums[i];
            int left = i+1;
            int right = nums.length - 1;

            while(left < right){

                
                int sum = nums[left] + nums[right];

                if(sum == target){

                    triplets.add(new ArrayList<>(Arrays.asList(nums[i], nums[left], nums[right])));
                    left++;
                    right--;

                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }

                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }

                } else if (sum > target){
                    right--;
                } else {
                    left++;
                }
                
            }

        }

        return triplets;
        
    }
}
