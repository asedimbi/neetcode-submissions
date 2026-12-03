class MedianFinder {

    private final PriorityQueue<Integer> leftMaxHeap;
    private final PriorityQueue<Integer> rightMinHeap;

    public MedianFinder() {
        leftMaxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        rightMinHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        
        if (leftMaxHeap.isEmpty() || num <= leftMaxHeap.peek()) {
            leftMaxHeap.offer(num);
        } else {
            rightMinHeap.offer(num);
        }
        
        balanceHeaps();
    }

    private void balanceHeaps(){

        if (leftMaxHeap.size() - rightMinHeap.size() > 1) {
            rightMinHeap.offer(leftMaxHeap.poll());
        } else if (rightMinHeap.size() - leftMaxHeap.size() > 1) {
            leftMaxHeap.offer(rightMinHeap.poll());
        } 
    }
    
    public double findMedian() {

        if(leftMaxHeap.size() == rightMinHeap.size()){
            return ((double) leftMaxHeap.peek() + rightMinHeap.peek()) / 2;
        } else if (leftMaxHeap.size() > rightMinHeap.size()){
            return leftMaxHeap.peek();
        } else {
            return rightMinHeap.peek();
        }
        
    }
}
