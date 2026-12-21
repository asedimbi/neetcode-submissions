/*

pile, pile, pile, ....

hours left to eat = h

eating rate = k per hour

in an hour -> choose a pile, if pile <= k, fully eaten
else, you have to spend more time.

cannot start a second pile in the same hour.
in one iteration, work only on one index of input array of piles

min rate k
such that all bananas are eaten within h

[1, 4, 3, 2]

// say if k is maxed
we still need len(arr) hours min to complete the piles.

at n -> k should be the max size of a pile


// say if we take all the h hours


input array -> if we take min and max -> O(n)

the max k is max value in array. no need to go beyond it
the min k is min value in array.

we take the midK = minK + (maxK - minK) / 2;
see if that satisfies t == h
if t > h then we need to increase the k so k = midK + 1
if t < h then we need to reduce the rate so k = midK - 1
where we get min (h - t) > 0 that is the k

*/
class Solution {
    public int minEatingSpeed(int[] piles, int h) {


        int maxRate = 0;

        for (int p : piles) {
            maxRate = Math.max(p, maxRate);
        }

        int l = 1;
        int r = maxRate;
        int minK = maxRate;

        while ( l <= r) {

            int k = l + (r - l) / 2;
            long t = timeToEat(piles, k);

            if( t <= h ){

                //feasible candidate
                minK = k;

                //search for a smaller rate
                r = k - 1; 

            } else {

                //rate has to increase
                l = k + 1; 

            }

        }

        return minK;
        
    }


    //O(n)
    private long timeToEat(int[] piles, int k) {
        long t = 0;

        for(int p : piles){

            t += p / k;
            t += (p % k > 0) ? 1 : 0;

        }

        return t;

    }
}
