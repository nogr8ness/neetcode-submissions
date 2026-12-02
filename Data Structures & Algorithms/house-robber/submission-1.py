class Solution:
    def rob(self, nums: List[int]) -> int:
        # dynamic programming
        # dp[i]: max from 0...i
        # Base cases:
        # 1 house -> value
        # 2 houses -> max value 

        # 3 houses -> max(1st + 3rd, 2nd)

        if len(nums) == 1:
            return nums[0]
        if len(nums) == 2:
            return max(nums[0], nums[1])
        
        dp = [nums[0], max(nums[0], nums[1])]

        for i in range(2, len(nums)):
            dp.append(max(dp[i-2] + nums[i], dp[i-1]))
            print(dp[i])
        
        return dp[-1]