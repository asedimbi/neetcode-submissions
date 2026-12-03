/*

distance is a sqrt. may be it is better to store in a double.
for each point we can compute distance to origin.
one point is always 0,0 
so the formula is sqrt(xi^2 + yi^2). 

if we save it in an array, sort it and return the k elements needed that will be nlongn
with additional space n

recommended is nlogk, with k space

similar to k largets elements. just that the comparision formula is different.

we could initialize a minHeap, with size K
keep adding points. 
but we use a custom comparator with a -> (sqrt(a[0]^2 + a[1]^2))
can we compare double value though for precision?

Integer and int -> autoboxing could be a problem too

Oh. its closest points, we will need a max heap


class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        PriorityQueue<Integer[]> maxHeap = new PriorityQueue<>(
            (a, b) -> Double.compare(Math.sqrt(b[0]*b[0] + b[1]*b[1]), Math.sqrt(a[0]*a[0] + a[1]*a[1]))
        );

        int[][] results = new int[k][2];

        for(int[] point: points){

            maxHeap.offer(new Integer[]{point[0], point[1]});

            if(maxHeap.size() > k){
                maxHeap.poll();
            }

        }

        // if(maxHeap.size() != k){
        //     System.out.println("Something went wrong!");
        //     return results;
        // }

        for(int i = 0; i < k; i++){
            Integer[] p = maxHeap.poll();
            results[i] = new int[]{p[0], p[1]};
        }

        return results;
    }
}


*/
/* Improvements

1) Java ^ operator is bitwise XOR. not power. use Math.pow or a*a for square
2) distance comparision can be done without applying squareroot. so no need to worry about double. but we should keep an eye for long
3) PriorityQueue<> generics allow any object. Integer, Double, etc. Though the primitive int is not an object
the int[] array is an object.
so we can use PriorityQueue<int[]>, which reduces a lot of problem with autoboxing and unboxing

*/

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0]*b[0] + b[1]*b[1], a[0]*a[0] + a[1]*a[1])
        );

        int[][] results = new int[k][2];

        for(int[] point: points){

            maxHeap.offer(point);

            if(maxHeap.size() > k){
                maxHeap.poll();
            }

        }

        for(int i = 0; i < k; i++){
            results[i] = maxHeap.poll();
        }

        return results;
    }
}
