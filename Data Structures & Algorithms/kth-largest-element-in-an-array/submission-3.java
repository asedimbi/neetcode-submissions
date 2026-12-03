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

        for (int num : nums) {
            if (minHeap.size() < k) {
                minHeap.offer(num);
            } else if (num > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(num);
            }
        }
        // System.out.println(maxHeap);

        return minHeap.peek(); 
        
    }
}
