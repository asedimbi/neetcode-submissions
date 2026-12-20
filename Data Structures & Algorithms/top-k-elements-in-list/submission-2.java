class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> freq = new HashMap<>();
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        for(int n : nums){
            freq.merge(n, 1, Integer::sum);
        }
        
        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            minHeap.offer(new int[]{entry.getKey(), entry.getValue()});

            if(minHeap.size() > k){
                minHeap.poll();
            }
        }

        int[] result = new int[k];
        for(int i = 0; i < k; i++){
            result[i] = minHeap.poll()[0];
        }

        return result;
    }
}
