class MedianFinder {

    private final PriorityQueue<Integer> leftMaxHeap;
    private final PriorityQueue<Integer> rightMinHeap;

    public MedianFinder() {
        leftMaxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        rightMinHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        
        if(leftMaxHeap.isEmpty()){
            leftMaxHeap.offer(num); //very first element in stream
            return;
        } else if (num <= leftMaxHeap.peek()){
            leftMaxHeap.offer(num);
        } else {
            rightMinHeap.offer(num);
        }
        
        balanceHeaps();
        return;
    }

    public void balanceHeaps(){

        while(Math.abs(leftMaxHeap.size() - rightMinHeap.size()) > 1){

            if(leftMaxHeap.size() > rightMinHeap.size()){
                rightMinHeap.offer(leftMaxHeap.poll());
            } else {
                leftMaxHeap.offer(rightMinHeap.poll());
            }
        } 
    }
    
    public double findMedian() {

        if(leftMaxHeap.size() == rightMinHeap.size()){
            return (leftMaxHeap.peek() + rightMinHeap.peek()) / 2.0 ;
        } else if (leftMaxHeap.size() > rightMinHeap.size()){
            return leftMaxHeap.peek();
        } else {
            return rightMinHeap.peek();
        }
        
    }
}
