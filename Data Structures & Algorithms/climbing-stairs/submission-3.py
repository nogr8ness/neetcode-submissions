class Solution:
    def climbStairs(self, n: int) -> int:
        # dp[i] stores # of ways for 1...n steps
        # dp[1] = 1, dp[2] = 2
        # for every new number: we either go to the one directly before or 2 before
        # since those are already calculated we just do dp[n-1] + dp[n-2]
        
        dp = [0, 1, 2]

        if n >= 3:
            for i in range(3, n+1):
                dp.append(dp[i-1] + dp[i-2])
        
        return dp[n]
