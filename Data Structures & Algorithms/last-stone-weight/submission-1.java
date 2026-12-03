/*
stones are already given. no addtions happen

step 1 - is to pick the two largest stones. Normally we could sort nlogn and give the last two
step 2 - smash x and y
         x < y -> insert an element y-x
         x > y -> insert an element x-y (which is essentially Math.abs(stone1 - stone2))
         if x == y -> math.abs is 0, no need to insert new.
step 3 -> check array size now and repeat if there are more than 1 stone
step 4 -> return the last stone weight or 0 if all are destroyed

Problem:
we will need to repeatedly sort the array. to get just the top 2 heaviest stones.
Instead. we could use a max heap and get the top 2 elements.
we could add to the heap when a new weight (x-y) is obtained from smash result.

why not min heap of size 2?
we will need to insert all elements again and again. instead with Max heap, we can do one init. and then just add an element logN cost everytime.
*/

class Solution {

    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        
        //Step 0
        for(int stone : stones){
            maxHeap.offer(stone);
        }

        //Loop
        while(maxHeap.size() > 1) {

            int w1 = maxHeap.poll();
            int w2 = maxHeap.poll();
            
            int w = w1 - w2;

            // int w = Math.abs(w1 - w2);// not req. w1 is always > w2 as we are polling from maxHeap one after another
            if(w != 0){
                maxHeap.offer(w);
            }

        }

        return  maxHeap.isEmpty() ? 0 : maxHeap.poll();

    }
}
