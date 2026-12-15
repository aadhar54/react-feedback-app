class Solution {

    public boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        int[] freq = new int[26];
        int distinctCharsNeeded = 0;

        // STEP 1: Understand our requirements.
        for (int i = 0; i < s1.length(); i++) {

            int index = s1.charAt(i) - 'a';

            freq[index]++;

            // First occurrence of this distinct character.
            if (freq[index] == 1) {
                distinctCharsNeeded++;
            }
        }

        int left = 0;

        // STEP 2: Expand the window.
        for (int right = 0; right < s2.length(); right++) {

            // Add incoming character.
            int incoming = s2.charAt(right) - 'a';

            freq[incoming]--; // remove from shopping list

            // Requirement for this character is fulfilled.
            if (freq[incoming] == 0) {
                distinctChars--;
            }

            // STEP 3: Shrink the window if it is too large.
            if (right - left + 1 > s1.length()) {

                int outgoing = s2.charAt(left) - 'a';

                freq[outgoing]++;

                // We now have a shortage of this character.
                // added back to shopping list
                if (freq[outgoing] == 1) {
                    distinctChars++;
                }

                left++;
            }

            // STEP 4: Check whether we found a permutation.
            if (right - left + 1 == s1.length() && distinctChars == 0) {

                return true;
            }
        }

        return false;
    }
}
