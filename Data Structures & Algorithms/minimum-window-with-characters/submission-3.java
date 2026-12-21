class Solution {
    public String minWindow(String s, String t) {

        Map<Character, Integer> tFreq = new HashMap<>();
        Map<Character, Integer> wFreq = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            tFreq.merge(t.charAt(i), 1, Integer::sum);
        }

        int bestStart = 0;
        int minLen = Integer.MAX_VALUE;
        int l = 0;

        for (int r = 0; r < s.length(); r++) {

            // Expand the window
            wFreq.merge(s.charAt(r), 1, Integer::sum);

            // Shrink while valid
            while (isValid(tFreq, wFreq)) {

                // Record the minimum valid window
                int len = r - l + 1;

                if (len < minLen) {
                    minLen = len;
                    bestStart = l;
                }

                // Remove outgoing character
                char d = s.charAt(l);
                wFreq.put(d, wFreq.get(d) - 1);
                l++;
            }
        }

        return minLen == Integer.MAX_VALUE
            ? ""
            : s.substring(bestStart, bestStart + minLen);
    }

    private boolean isValid(
        Map<Character, Integer> tFreq,
        Map<Character, Integer> wFreq) {

        for (Map.Entry<Character, Integer> entry : tFreq.entrySet()) {

            if (wFreq.getOrDefault(entry.getKey(), 0)
                    < entry.getValue()) {
                return false;
            }
        }

        return true;
    }
}