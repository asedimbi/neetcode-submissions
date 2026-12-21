/*
lower case eng chars

t is what we are finding in s
t -> freq char array
w -> window -> freq char array
can have other chars unimportant.
should have atleast expected count of the freq of necessary chars in t freq.

keep a priv compare method.

obviously window.
expand as long as we are having less than needed
shorten while we still have valid window.

comparing string freq arrays is O(26) -> O(1)

upper case and lower case !!!

*/
class Solution {
    public String minWindow(String s, String t) {
        
        Map<Character, Integer> tFreq = new HashMap<>();
        Map<Character, Integer> wFreq = new HashMap<>();

        String result = "";

        for(char c : t.toCharArray()){
            tFreq.merge(c, 1, Integer::sum);
        }

        int l = 0;
        for(int r = 0; r < s.length(); r++){

            char c = s.charAt(r);

            //1. include new char to the end of window
            wFreq.merge(c, 1, Integer::sum);

            //2. as long as valid reduce from front of window
            // check min length each time
            while(isValid(tFreq, wFreq)){
                
                if(result == ""){
                    result = s.substring(l, r + 1);
                    System.out.println("result : " + result);
                } else {
                    result = (result.length() > (r - l + 1)) ? s.substring(l, r + 1) : result;
                }
                
                char d = s.charAt(l);
                int count = wFreq.get(d);
                if(d == 1){
                    wFreq.remove(d);
                } else {
                    wFreq.put(d, count-1);
                }

                l++;
            }

        }

        return result;

    }


    private boolean isValid(Map<Character, Integer> tFreq, Map<Character, Integer> wFreq){

        for(Map.Entry<Character, Integer> entry : tFreq.entrySet()){
            
            char k = entry.getKey();
            int f = entry.getValue();

            if(wFreq.getOrDefault(k, 0) < f){
                return false;
            }
        }

        return true;

    }
}
