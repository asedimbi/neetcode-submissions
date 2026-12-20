/*
only lower case letters
we can use char arrays

Array.equals should be O(1) for O(26)

s2 contains a variant of s1

we make freq array of s1
and check along s2 if any window matches this freq array

since its a permutation, it should be continuous. should not have diff chars
in the window

window size should be same as s1 length

*/
class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s2.length() < s1.length()){
            return false;
        }

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for(char c : s1.toCharArray()){
            freq1[c - 'a']++;
        }

        int w = s1.length();
        int l = 0;
        int r = w-1;

        for(char c : s2.substring(0, r).toCharArray()){
            freq2[c - 'a']++;
        }

        while(r < s2.length()){

            //add next char to window
            freq2[s2.charAt(r) - 'a']++;
        
            //check
            if(Arrays.equals(freq1, freq2)){
                return true;
            }
            
            //remove one char from front
            freq2[s2.charAt(l) - 'a']--;

            //slide window
            l++;
            r++;

        }

        return false;
        
    }
}
