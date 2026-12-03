/*
Make a minHeap
keep a size of k
offer all elements.
poll when size>k

remaining size of maxHeap is k
the top is the kth largest num

*/
class Solution {
    public int findKthLargest(int[] nums, int k) {

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for(int num : nums){
            minHeap.offer(num);

            if(minHeap.size() > k){
                minHeap.poll();
            }
        }
        // System.out.println(maxHeap);

        return minHeap.isEmpty() ? -1 : minHeap.peek(); 
        
    }
}
