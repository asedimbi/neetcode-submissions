/*

should we find pivot
and make the problem as simple binary search to the left or right or equal to pivot?


is there a way to search without finding pivot?


*/
class Solution {
    public int search(int[] nums, int target) {


        //Find the pivot

        int l = 0;
        int r = nums.length - 1;

        while(l < r) {

            int mid = l + (r - l) / 2;

            if(nums[mid] > nums[r]) {
                l = mid + 1;
            } else {
                r = mid;
            }

        }

        int pivot = r; //pivot is the smallest in the array

        //find the searchable part of array
        if(target == nums[pivot]){
            return pivot;
        } else if (target >= nums[0] && pivot != 0){
            l = 0;
            r = pivot - 1;
        } else {
            l = pivot + 1;
            r = nums.length - 1;   
        }

        // binary search
        while (l <= r){

            int mid = l + (r - l) / 2;

            if (nums[mid] == target){
                return mid;
            } else if (nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }

        }

        //not found anywhere
        return -1;

    }
}
