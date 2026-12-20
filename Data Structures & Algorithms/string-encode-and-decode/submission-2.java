class Solution {

    public String encode(List<String> strs) {

        //seperation character
        //length of the next word
        // :5:Hello:5:World:

        StringBuilder sb = new StringBuilder();
        for(String word : strs){

            int l = word.length();
            sb.append(":" + l + ":");
            sb.append(word);

        }

        return sb.toString();


    }

    public List<String> decode(String str) {

        // :5:Hello:5:World:
        // start,end -> substring, Integer.valueOf(String) -> l
        // start = end+1, end = start + l;


        int n = str.length();
        int i = 0;
        List<String> result = new ArrayList<>();

        while(i < n){

            int p1 = i;
            int p2 = str.indexOf(":", p1+1);
            
            int l = Integer.parseInt(str.substring(p1+1 , p2));
            int start = p2 + 1;
            int end = start + l;

            result.add(str.substring(start, end));

            i = end;

        }

        return result;

    }
}
