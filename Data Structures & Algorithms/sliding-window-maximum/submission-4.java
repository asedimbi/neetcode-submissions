/*
Sliding Window Maximum - Monotonic Deque (storing values)

Intuition:
- Maintain a deque of potential maximum candidates in decreasing order.
- The front of the deque always represents the maximum of the current window.
- The deque does not necessarily contain all elements of the window.

When an incoming element is greater than an existing element:
- The smaller element can never become the maximum while the incoming
  element remains in the window.
- The smaller element will also expire before the incoming element.
- Hence, safely eliminate smaller elements from the back of the deque.

Pseudo code:

Initialize deque
Initialize result array of size n - k + 1

For every incoming element nums[r]:

    1. Remove expired candidate:
        If r >= k:
            outgoing element = nums[r - k]

            If outgoing element == front of deque:
                Remove front

    2. Eliminate inferior candidates:
        While deque is not empty AND incoming element > back of deque:
            Remove back

    3. Add incoming element to back of deque

    4. Record result:
        If r >= k - 1:
            result[r - k + 1] = front of deque

Return result

Important:
- Remove strictly smaller elements, NOT equal elements.
  Duplicate values must be preserved when storing values instead of indices.
- Deque size is NOT the window size.
- Front removal handles expired candidates.
- Back removal handles inferior candidates.
- No need to search for the next maximum when the current maximum expires.

Time Complexity: O(n)
    Each element is inserted once and removed at most once.

Auxiliary Space Complexity: O(k)
    The deque holds at most k candidates.
*/


class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        int[] result = new int[n - k + 1];

        Deque<Integer> queue = new ArrayDeque<>();

        for (int r = 0; r < n; r++) {

            // 1. Remove expired indices from front
            if (r >= k && !queue.isEmpty() 
                        && queue.peekFirst() == nums[r - k]) {

                queue.pollFirst();
            }

            // 2. Eliminate smaller candidates from back
            while(!queue.isEmpty() && nums[r] > queue.peekLast()){
                queue.pollLast();
            }

            // 3. Insert current index at back
            queue.offerLast(nums[r]);

            // 4. Record maximum if window is full
            if (r >= k - 1) {
                result[r - k + 1] = queue.peekFirst();
            }
        }

        return result;
        
    }
}
