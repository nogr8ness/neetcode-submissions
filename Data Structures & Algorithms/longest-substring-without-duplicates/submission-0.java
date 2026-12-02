class Solution {

    /*  
        Two pointer approach
        -Both start at 0
        -No duplicate - inc r
        -Duplicate - inc l
        -HashSet<Character>
    */

    public int lengthOfLongestSubstring(String s) {

        if(s.length() <= 1)
            return s.length();

        int maxLength = 1;
        int l = 0, r = 0;

        HashSet<Character> set = new HashSet<>();

        while(r < s.length()) {

            //Not a duplicate
            if(!set.contains(s.charAt(r))) {
                maxLength = Math.max(maxLength, r - l + 1);
                set.add(s.charAt(r));
                r++;
            }
            //Duplicate
            else {
                set.remove(s.charAt(l));
                l++;
            }
        }

        return maxLength;
    }
}
