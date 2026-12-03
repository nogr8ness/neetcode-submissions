class Solution:
    def rob(self, nums: List[int]) -> int:
        # dp_1 goes from left house to second house from last
        # dp_2 goes from right house to second house from left

        # Then, the result is the maximum of those two arrays
        # This works b/c we can either include the first or last house in our calculation

        # Base cases:
        # 1 house -> take first house
        # 2 houses -> max of the two houses

        # Recursive case:
        # For 3 houses, either take first and third or only second
        # max(dp[i-2] + nums[i], dp[i-1])
        # reverse this for dp_2

        if len(nums) == 1:
            return nums[0]
        if len(nums) == 2:
            return max(nums[0], nums[1])

        dp_1 = [nums[0], max(nums[0], nums[1])]
        dp_2 = [nums[-1], max(nums[-1], nums[-2])]

        if len(nums) > 2:
            for i in range(2, len(nums) - 1):
                dp_1.append(max(dp_1[i-2] + nums[i], dp_1[i-1]))
                dp_2.append(max(dp_2[i-2] + nums[-i-1], dp_2[i-1]))
        
        return max(dp_1.pop(), dp_2.pop())