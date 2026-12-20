class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> freq = new HashMap<>();

        for(int n : nums){
            freq.merge(n, 1, Integer::sum);
        }

        List<List<Integer>> buckets = new ArrayList<>();
        for(int i = 0; i <= nums.length; i++){
            buckets.add(new ArrayList<>());
        }

        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            int n = entry.getKey();
            int f = entry.getValue();

            buckets.get(f).add(n);
        }

        List<Integer> res = new ArrayList<>();

        for (int i = nums.length; i >= 0; i--) {

            for (int num : buckets.get(i)) {

                res.add(num);

                if (res.size() == k) {
                    return res.stream()
                            .mapToInt(Integer::intValue)
                            .toArray();
                }
            }
        }

        return res.stream().mapToInt(Integer::intValue).toArray();
        
    }
}
