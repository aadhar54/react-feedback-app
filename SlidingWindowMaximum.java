class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int[] result = new int[nums.length - k + 1];

        // Stores indices in decreasing order of their values
        Deque<Integer> deque = new ArrayDeque<>();

        for (int right = 0; right < nums.length; right++) {

            int left = right - k + 1;

            // STEP 1: Remove expired element from the front
            if (!deque.isEmpty() && deque.peekFirst() < left) {
                deque.pollFirst();
            }

            // STEP 2: Remove useless candidates from the back
            while (!deque.isEmpty() &&
                   nums[deque.peekLast()] <= nums[right]) {

                deque.pollLast();
            }

            // STEP 3: Add the current index
            deque.offerLast(right);

            // STEP 4: Store maximum once window is complete
            if (left >= 0) {
                result[left] = nums[deque.peekFirst()];
            }
        }

        return result;
    }
}
