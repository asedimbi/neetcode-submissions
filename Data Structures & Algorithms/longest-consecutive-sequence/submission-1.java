
        //if every num is added to a set
        // for a num, if we have num-1 in the set it can be put in a sequence
        // for a num, if num + 1 is in the set, the sequence can be increased.

        // if we know what is the head of each number's sequence
        //

        /*
        

        set numsSet;
        set visited;


        start with one num in numsSet:

            if num in visited
                continue;

            add num to visited;
            l = 1;

            temp = num + 1
            while(temp is in numSet) add temp to visited; temp++; l++;

            temp = num - 1;
            while(temp is in numSet) add temp to visited; temp--; l++;

            longest = max(longest, l);


        */

class Solution {
    public int longestConsecutive(int[] nums) {
        
        Set<Integer> numSet = new HashSet<>();
        for(int num : nums){
            numSet.add(num);
        }

        Set<Integer> visited = new HashSet<>();

        int longest = 0;

        for(int num : numSet){

            if(visited.contains(num)){
                continue;
            }

            //new sequence

            int l = 1;

            //go forward in sequence
            int n = num + 1;
            while(numSet.contains(n)){
                visited.add(n);
                l++;
                n++;
            }

            //go backwards in sequence
            n = num - 1;
            while(numSet.contains(n)){
                visited.add(n);
                l++;
                n--;
            }

            longest = Math.max(longest, l);

        }

        return longest;

    }
}
