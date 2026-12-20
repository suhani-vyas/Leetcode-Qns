class Solution {
    public int beautySum(String s) {
         int ans = 0;

         //kahan se substring start ho
        for (int i = 0; i < s.length(); i++) {
     int freq[] = new int[26];
            
            //kahan tak chale like:
          //   a, ab, abc then b, bc then c
            for (int j = i; j < s.length(); j++) {

                // Increase frequency of current character
                freq[s.charAt(j) - 'a']++;
                int max = 0;
                int min = Integer.MAX_VALUE;

                // Find maximum and minimum frequency
                for (int k = 0; k < 26; k++) {

                    // Consider only characters present in substring
                    if (freq[k] > 0) {

                        if (freq[k] > max) {
                            max = freq[k];
                        }
                        if (freq[k] < min) {
                            min = freq[k];
                        }
                    }
                }
                ans = ans + (max - min);
            }
        }
        return ans;
    }

}