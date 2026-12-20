class Solution {
    public boolean isPalindrome(String s) {

        //check first char against last char and meet in the middle

        int i = 0;
        int j = s.length() - 1;

        while(i <= j){

            if(!Character.isLetterOrDigit(s.charAt(i))){
                i++;
                continue;
            }

            if(!Character.isLetterOrDigit(s.charAt(j))){
                j--;
                continue;
            }

            char a = Character.toUpperCase(s.charAt(i));
            char b = Character.toUpperCase(s.charAt(j));
            if(a != b){
                return false;
            } 

            i++;
            j--;

        }

        return true;
        
    }

    // private boolean isAlphaNum(char c){

    //     if((c >= '0' && c <= '9')
    //         || (c >= 'a' && c <= 'z')
    //         ||(c >= 'A' && c <= 'Z')
    //     ){
    //         return true;
    //     }

    //     return false;
    // }
    
}
