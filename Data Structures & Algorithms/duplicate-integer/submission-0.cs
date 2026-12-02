public class Solution {
    public bool hasDuplicate(int[] nums) {
        List<int> contained = new List<int>();

        foreach(int num in nums) {
            if(contained.Contains(num))
                return true;
            else
                contained.Add(num);
        }

        return false;
    }
}
