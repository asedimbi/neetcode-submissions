/*
Make a maxHeap
keep a size of k
offer all elements.
poll when size>k

remaining size of maxHeap is k
the top is the kth largest num

*/
class Solution {
    public int findKthLargest(int[] nums, int k) {

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>();

        for(int num : nums){
            maxHeap.offer(num);

            if(maxHeap.size() > k){
                maxHeap.poll();
            }
        }
        // System.out.println(maxHeap);

        return maxHeap.isEmpty() ? -1 : maxHeap.peek(); 
        
    }
}
