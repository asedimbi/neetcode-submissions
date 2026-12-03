//we could use char frequency array as we have A to Z 26 task types
        //we could use a freq map

        //say we have

        /*
        A -> 10
        B -> 15
        C -> 5
        D,E,F,G,H,I -> all are 1

        n "the gap needed" = 3

        between A and A we need to do 3 other tasks if possible to get min time
        between any two identical task types

        we should start with the max repeated task and then choose to fill gaps with
        non repeated or least repeated ones

        so, we need the highest repeated task
        and lowest repeated task at each each time
        oh, may be "n" non repeated or lowest repeated tasks?

        no need.

        We could just do

        A, B, C, D, then A, B, C, E, then, ...
        A,B,idle,idle, A,B,idle, idle etc.


        Map of tasks
        
        Map.size() < n
        implies, even from first allocation, we need to use n-mapsize() idles

        A -> 10
        B -> 15
        C -> 5
        D -> 2

        n = 3

        the least repeitivie task say D -> 2
        we can compute that for 2 iterations we fill
        BACD,BACD,BAC(idle)

        then for the next least repeated task
        we use
        BAC(idle) * 3 times (c is already used twice before)

        iterations so far  5
        D, C are done
        A -> 5
        B -> 10

        next we should use 
        BA(idle)(idle) * map.get(next least freq task : 'A') -> 5
        A is done

        next we should use

        B(idle)(idle)(idle) * map.get(next least freq task : 'B') -> 5


        minheap can give next smallest always.
        but why not sorting?

        O(m) time, and O(1) space

        yes, if we have only 26 chars, then sorting is constant, space is constant


        */


        /*
        Correction needed
        --------------------



        2. Where your intuition goes wrong
You mentioned that we should fill the gaps using the least frequent tasks.

Consider:
A → 4
B → 4
C → 1
D → 1

n = 2


Approach 1 — Prioritize least frequent tasks to fill gaps
Takes 13 CPU cycles

Approach 2 — Prioritize most frequent tasks
Takes 11 CPU cycles

we should take Aproach 2.
but with that, if we kee allocating A, its freq reduces, and at some point, C might become most freq.
We should always know which is the highest freq at this cpu cycle.

we could take a maxHeap

remove and add the top element, while we decrement its freq value. (should do that even in the original Map?)
for a block of n+1 cpu cycles

fill the seq with highest feq tasks, and idles if any cycles are remaining.
decrement the freq of allocated task.

heap should be shuffled now?

say we have 26 task types,
we could poll n+1 every cycle, allocate them, reduce freq, reinsert them.

in the next cycle, the heap re-adjusts and we get the next best set.

if heap size is smaller than n+1, then we use idles to compensate.

*/


class Solution {
    public int leastInterval(char[] tasks, int n) {

        if(n == 0){
            return tasks.length;
        }

        Map<Character, Integer> freq = new HashMap();
        
        PriorityQueue<Map.Entry<Character, Integer>> maxHeap =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(b.getValue(), a.getValue())
            );

        int totalTasks = tasks.length;

        for (char c : tasks) {
            freq.merge(c, 1, Integer::sum);
        }

        maxHeap.addAll(freq.entrySet());

        int cycles = 0;

        while(totalTasks > 0){

            Map<Character, Integer> batch = new HashMap();

            for(int i = 0; i < n+1 && totalTasks > 0; i++){

                if(!maxHeap.isEmpty()){

                    Map.Entry<Character, Integer> task = maxHeap.poll();

                    if(task.getValue() > 1){
                        batch.put(task.getKey(), task.getValue()-1);
                    }

                    totalTasks--;
                }

                cycles++;
            }

            //reinsert into heap the removed tasks names and counts
            maxHeap.addAll(batch.entrySet());

        }

    
        return cycles;        
    }
}
