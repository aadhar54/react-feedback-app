class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        // check s1 is bigger than s2
        if(s1.length() > s2.length()){
            return false;
        }

        int [] freq = new int[26];
        int distinctChars = 0;

        // map freq arr to s1 chars
        for(char ch : s1.toCharArray()){
            int index = ch - 'a';
            freq[index]++;

            if(freq[index] == 1){
                distinctChars++;
            }
        }

        int left = 0;

        for(int right = 0; right < s2.length(); right++){
            int index = s2.charAt(right) - 'a';

            // incoming in window so I remove from shopping list
            freq[index]--;

            if(freq[index] == 0){
                // means requirement of that distinct char fullfilled
                distinctChars--;
            }

            
            // if window length greater than s1 len
            //remove from window

            if(right - left + 1 > s1.length()){
                // remove from window, add back to shopping list
                index = s2.charAt(left) - 'a';
                freq[index]++;
                left++;

                if(freq[index] == 1){
                    // number of distinct chars to be cleared increases
                    distinctChars++;
                }
            }


            // check if all elements are zero in freq 
            // and window len is s1 len
            // if(checkIfAllZero(freq) && (right - left + 1 == s1.length())){
            //     return true;
            // }

            if(distinctChars == 0 && (right - left + 1 == s1.length())){
                return true;
            }

        }

        return false;

    }

    boolean checkIfAllZero(int [] arr){
        for(int num : arr){
            if(num != 0){
                return false;
            }
        }
        return true;
    }
}
