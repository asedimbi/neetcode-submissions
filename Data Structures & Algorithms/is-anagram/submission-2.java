class Solution {
    public boolean isAnagram(String s, String t) {

        char[] c1 = new char[26];
        char[] c2 = new char[26];

        for(char c: s.toCharArray()){
            int i = c - 'a';
            c1[i] += 1;
        }

        for(char c: t.toCharArray()){
            int i = c - 'a';
            c2[i] += 1;
        }

        for(int i = 0; i<26; i++){
            if(c1[i] != c2[i]){
                return false;
            }
        }

        return true;

    }
}
