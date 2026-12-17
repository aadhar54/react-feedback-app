class Solution {

    public String minWindow(String s, String t) {

        // If our requirements are bigger than the
        // available string, no answer is possible.
        if (t.isEmpty() || t.length() > s.length()) {
            return "";
        }

        int[] freq = new int[128];
        int distinctChars = 0;

        // STEP 1 - Prepare our shopping list.

        for (int i = 0; i < t.length(); i++) {

            char ch = t.charAt(i);

            freq[ch]++;

            if (freq[ch] == 1) {
                distinctChars++;
            }
        }

        int left = 0;

        // Store the smallest valid window found so far.
        int minLen = Integer.MAX_VALUE;
        int bestStart = 0;


        // STEP 2 - Expand the window.

        for (int right = 0; right < s.length(); right++) {

            char incoming = s.charAt(right);

            // Incoming character enters the window.
            // Remove it from our shopping list.
            freq[incoming]--;

            if (freq[incoming] == 0) {

                // Requirement for this character fulfilled.
                distinctChars--;
            }


            // STEP 3 - All requirements are fulfilled.
            // Try to make the window smaller.

            while (distinctChars == 0) {

                // Record the current valid window
                // if it is smaller than our previous answer.

                int windowLen = right - left + 1;

                if (windowLen < minLen) {

                    minLen = windowLen;
                    bestStart = left;
                }


                // STEP 4 - Remove the leftmost character.

                char outgoing = s.charAt(left);

                // Add it back to our shopping list.
                freq[outgoing]++;

                if (freq[outgoing] == 1) {

                    // A previously fulfilled requirement
                    // has become unfulfilled.

                    distinctChars++;
                }

                left++;
            }
        }


        // STEP 5 - No valid window was found.

        if (minLen == Integer.MAX_VALUE) {
            return "";
        }

        // Return the smallest valid substring.
        return s.substring(bestStart, bestStart + minLen);
    }
}
