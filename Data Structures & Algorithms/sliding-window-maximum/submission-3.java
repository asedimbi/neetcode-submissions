/*
if we check max in each window slide
it will be O(n*mlogm)

need a sliding window
l, r = l+k - 1

for the first window we can find max

expand window, if max did not change keep as is

elements before the window max are all not determining output
when window size is k, and new ele has to be added,
we drop front, take in the new ele, and keep dropping from front
while we reach new maxima


again

we have a queue
head is current max
if we add a new ele, if that is greater than head
drop the front until current element. queue will have only the latest max

keep adding as long as ele are smaller.

when window size is reached
drop head. find new max.
and drop elements until the new max?

when a new element is being added to the end,
remove any elements smaller than that from the back.
so that when head is removed, the next head is automaticaly the new max

*/
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        int[] result = new int[n - k + 1];

        Deque<Integer> queue = new ArrayDeque<>();

        for (int r = 0; r < n; r++) {

            // 1. Remove expired indices from front
            if (r >= k && !queue.isEmpty() 
                        && queue.peekFirst() == nums[r - k]) {

                queue.pollFirst();
            }

            // 2. Eliminate smaller candidates from back
            while(!queue.isEmpty() && nums[r] > queue.peekLast()){
                queue.pollLast();
            }

            // 3. Insert current index at back
            queue.offerLast(nums[r]);

            // 4. Record maximum if window is full
            if (r >= k - 1) {
                result[r - k + 1] = queue.peekFirst();
            }
        }

        return result;
        
    }
}
