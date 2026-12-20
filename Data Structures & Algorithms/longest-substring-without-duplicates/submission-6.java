/*

l          r
xyxabcdkem
           b

     l     r
_____cdkem b
remove elements from Set

*/
class Solution {
    public int lengthOfLongestSubstring(String s) {

        Set<Character> window = new HashSet<>();
        int maxLen = 0;

        for(int r = 0, l = 0; r < s.length(); r++){

            char c = s.charAt(r);

            if(!window.contains(c)){
                window.add(c);
                maxLen = Math.max(maxLen, window.size());
                continue;
            } else {

                while(window.contains(c)){
                    window.remove(s.charAt(l));
                    l++;
                }

                window.add(c);
                // maxLen = Math.max(maxLen, window.size());

            }

        }

        return maxLen;
        
    }
}
