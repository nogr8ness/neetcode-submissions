class Solution {

    /*

        for every num in array:
            check if it exists in set
            -if yes, return true

            add to set
        return false
    */

    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<Integer>();

        for(int num : nums) {
            if(set.contains(num))
                return true;
            
            set.add(num);
        }

        return false;
    }
}