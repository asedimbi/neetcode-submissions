class Solution {

    public List<String> findItinerary(List<List<String>> tickets) {

        Map<String, PriorityQueue<String>> adjMap = new HashMap<>();

        for (List<String> ticket : tickets) {

            String from = ticket.get(0);
            String to = ticket.get(1);

            adjMap.computeIfAbsent(from, k -> new PriorityQueue<>())
                  .offer(to);
        }

        List<String> itinerary = new ArrayList<>();

        dfs("JFK", adjMap, itinerary);

        Collections.reverse(itinerary);

        return itinerary;
    }

    private void dfs(String curr,
                     Map<String, PriorityQueue<String>> adjMap,
                     List<String> itinerary) {

        PriorityQueue<String> neighbors = adjMap.get(curr);

        while (neighbors != null && !neighbors.isEmpty()) {

            String next = neighbors.poll();

            dfs(next, adjMap, itinerary);
        }

        itinerary.add(curr);
    }
}