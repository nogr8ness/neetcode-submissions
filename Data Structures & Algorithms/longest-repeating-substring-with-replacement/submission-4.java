class Solution {

    /*
        AAABABB, k=2

        AABAB 2<=k? Yes
        HashMap<Character, Integer> [A: 3, B: 2, C: 1]
        length - A

        Two Pointer
        -valid: inc r
        -invalid: inc l
        -length is r-l+1
        -repeat until r reaches end

        O(26 * n) -> O(n)
        O(1) space
    */

    public int characterReplacement(String s, int k) {
        int maxLength = 1;
        HashMap<Character, Integer> map = new HashMap<>();

        int l = 0, r = 0;

        while(r < s.length()) {
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);

            //Find num of most frequent character
            int mostFrequent = 0;
            for(Character c : map.keySet()) {
                mostFrequent = Math.max(mostFrequent, map.get(c));
            }

            //How many replacements we want to make
            int num = (r - l + 1) - mostFrequent;

            if(num <= k) {
                maxLength = Math.max(maxLength, r - l + 1);
                r++;
            }
            else {
                map.put(s.charAt(l), map.get(s.charAt(l))-1);
                l++;
                r++;
            }

            
        }

        return maxLength;
    }
}
