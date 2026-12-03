/*

Everytime an add() is called, 
if we put the element on a min heap of size k
let the size become k+1 momentarily. We poll until the size is k again.
the if we peek() at the top, we can tell the kth largest element.

we are not required to store the stream itself. we only need the kth largest at every add()
*/
class KthLargest {

    private final PriorityQueue<Integer> minHeap = new PriorityQueue();
    private final int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        
        for(int num : nums){
            minHeap.offer(num);

            if(minHeap.size() > k){
                minHeap.poll();
            }
        }

    }
    
    public int add(int val) {
        minHeap.offer(val);

        if(minHeap.size() > k){
            minHeap.poll();
        }

        return minHeap.peek();
    }
}
