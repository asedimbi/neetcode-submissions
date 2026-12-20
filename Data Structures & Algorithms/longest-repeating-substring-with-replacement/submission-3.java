class Solution {
    public int characterReplacement(String s, int k) {

        int[] freq = new int[26];

        int maxWinLen = 0;
        int l = 0;

        for(int r = 0; r < s.length(); r++){

            char c = s.charAt(r);

            //add incoming element to window
            freq[c - 'A']++;

            //if not valid, shrink window until valid
            // while "replacements used" > k
            while((r - l + 1) - getMaxFreq(freq) > k ){

                freq[s.charAt(l) - 'A']--;
                l++;               
            }

            //check size of valid window
            maxWinLen = Math.max(maxWinLen, (r - l + 1));

        }

    return maxWinLen;
        
    }


    private int getMaxFreq(int[] freq){

        int max = 0;
        for(int f : freq){
            max = Math.max(max, f);
        }

        return max;
    }
}
