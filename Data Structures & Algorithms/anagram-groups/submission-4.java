class Solution {

    /*
        Strategy
        -HashMap<String[26], List<String> to map char count to words
        
        How to keep track of char counts?
        -'a' - 'a' = 0
        -'b' - 'a' = 1 ...

        {[a,c,t], ["act"] ; [p,o,t,s], ["pots", "tops"] ; }
    */

    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for(String s : strs) {
            int[] countArr = new int[26];

            for(char c : s.toCharArray()) {
                countArr[c - 'a']++;
            }

            String count = Arrays.toString(countArr);

            if(!map.containsKey(count)) {
                map.put(count, new ArrayList<>());
                map.get(count).add(s);
            }
            else {
                map.get(count).add(s);
            }
        }

        return new ArrayList<>(map.values());
    }
}
