/**

if endword not in the list, then return 0

all words are of same length.
all are a to z only.

word1 can be changed to word2 if only one char is different in both.
should we write a util method to cound differences?

then to transform, we flip that one char.

if we have a seq

bword, cword, dword, eword, ....
and out target is eword

it is not clear in the prob if we can directly pick eword or if we should always start with word at index 0
bword.
actually we are given the word to start with beginword. this may likely be not in the list

should we always traverse in index + 1 steps?
it actually says we can pick anyword from the word list as transform target with 1 flip.
then again any word. i guess we can exclude already picked word.

Things we learned about words
-> words are inturn Tries or Trees. may or may not be really useful here

to find if endword is present in the list. its a O(n)
we could do reverse transformation from endword to beginword and it will be the same result.

we should have words that are 1 diff from beginword -> (w1, w2, w3)
then a list of 1 dist words for each of them


                              bw                                    
            w1                         w2                     w3
       w5       w6                w8       w4                     w7
     w8   w10     w11          ew           w12                      
    ew                                                              
                                                                  


bw to ew has shortes way bw -> w2 -> w8 -> ew
w8 can be approached in a diff way as well.

here we are talking as if we will simply do string buffer edits and keep track of many words.


what if we represent all 26 chars as verices
and then make edges where we see two chars adjacent to each other.

when we have to flip a word to another word by making just one change, it is like 
removing one edge and forming another edge. if we made two separate graphs for each
if it were all the same graph of 26 and we are focussing on a subgraph of it. we just need to know that 


bat and cat have a-t common. c-a b-a has to be the change? should we even do any change here?

two words should be the same graph except for one edge difference. (w1 -> w2)

then that word will be compared against another word that also has just one edge diff (w2 -> w3)

Then there is levenstine distance, we are not really in need of that. we can just see how many chars are diff between words
its not about changing one word to another in shortest no of edits, but we know we are allowed only 1 edit

its about traversing all the words efficiently without causing O(N) repeatedly and going to exponential times

order of chars matter

bat, abt , tab, are same graphs
but cat to abt is not one char change

directed edges actually help in this case

(c-a, a-t) -> (b-a, a-t) -> (b-a, a-g) -> (s-a, a-g)

take a set of char[2] for each word, and then count diffs?
we dont need to actually transform anything
we just need to know what are 1 change away for given word,
then 1 change away from those words (all from give word list)
and we just have to dfs traverse until the target endword
while doing so we may have multiple paths, and we should find the shortest one.


does dijkstra give shortest path between two nodes?
DFS with a return value of distance can do the same if we do a Min comparision globally



*/
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        if(wordList == null || wordList.size() == 0){
            return 0;
        }

        int result = 0;
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();

        queue.offer(beginWord);
        int currLevelLen = 1;

        while(!queue.isEmpty()){

            String w1 = queue.poll();
            System.out.println(w1 + "  " + result);
            currLevelLen--;

            for(String w2 : wordList){
                
                if(visited.contains(w2)){
                    continue;
                }

                if(diff(w1, w2) == 1){
                    visited.add(w2);
                    if(w2.equals(endWord)){
                        return result + 1 + 1;
                    }
                    queue.offer(w2);   
                }
            }

            if(currLevelLen == 0){
                result++;
                currLevelLen = queue.size();
            }

        }

        return 0;
    }

    private int diff(String a, String b){

        char[] w1 = a.toCharArray();
        char[] w2 = b.toCharArray();

        int count = 0;

        for(int i = 0 ; i < w1.length ; i++){
            count += (w1[i] != w2[i]) ? 1 : 0;
            if(count > 1){
                return count;
            }
        }

        return count;
    }
}


