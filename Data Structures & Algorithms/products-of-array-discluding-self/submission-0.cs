public class Solution {
    public int[] ProductExceptSelf(int[] nums) {
        int[] ans = new int[nums.Length];

        int product = 1;
        bool hasZero = false;
        foreach(int num in nums) {
            if(num == 0 && !hasZero) {
                hasZero = true;
            }
            else {
                product *= num;
            }
            
            
        }

        for(int i = 0; i < nums.Length; i++) {
            if(hasZero && nums[i] == 0)
                ans[i] = product;
            else if(hasZero && nums[i] != 0)
                ans[i] = 0;
            else
                ans[i] = product / nums[i];
        }

        return ans;
    }
}
