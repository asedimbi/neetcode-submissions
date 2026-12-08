class Solution {

    public int ladderLength(String beginWord,
                            String endWord,
                            List<String> wordList) {

        if (!wordList.contains(endWord)) {
            return 0;
        }

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();

        queue.offer(beginWord);
        visited.add(beginWord);

        int level = 1;

        while (!queue.isEmpty()) {

            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {

                String curr = queue.poll();

                if (curr.equals(endWord)) {
                    return level;
                }

                for (String nbr : wordList) {

                    if (!visited.contains(nbr) &&
                        isOneCharDifferent(curr, nbr)) {

                        visited.add(nbr);
                        queue.offer(nbr);
                    }
                }
            }

            level++;
        }

        return 0;
    }

    private boolean isOneCharDifferent(String a, String b) {

        int count = 0;

        for (int i = 0; i < a.length(); i++) {

            if (a.charAt(i) != b.charAt(i)) {
                count++;

                if (count > 1) {
                    return false;
                }
            }
        }

        return count == 1;
    }
}